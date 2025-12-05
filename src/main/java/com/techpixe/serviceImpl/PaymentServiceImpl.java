package com.techpixe.serviceImpl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.Utils;
import com.techpixe.dto.EventPaymentUsersDetailsResponseDTO;
import com.techpixe.dto.PaymentRequestDTO;
import com.techpixe.dto.PaymentVerificationRequest;
import com.techpixe.entity.Event;
import com.techpixe.entity.OrderEntity;
import com.techpixe.entity.Payment;
import com.techpixe.exception.PaymentVerificationFailedException;
import com.techpixe.repository.EventRepository;
import com.techpixe.repository.OrderRepository;
import com.techpixe.repository.PaymentRepository;
import com.techpixe.service.PaymentService;
import com.techpixe.service.WalletService;

@Service
public class PaymentServiceImpl implements PaymentService
{
	@Autowired
	private PaymentRepository paymentRepository;
	
	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private EventRepository eventRepository;
	
	@Autowired
	private WalletService walletService;
	
	@Autowired
	private RazorpayClient razorpayClient;
	
	@Value("${razorpay.secret.key}")
	private String razorpaySecret;

	@Override
    public OrderEntity createOrder(int amount) throws Exception 
	{
        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", amount * 100); // paise
        orderRequest.put("currency", "INR");
        orderRequest.put("payment_capture", 1);

        Order order = razorpayClient.Orders.create(orderRequest);

        OrderEntity entity = new OrderEntity();
        entity.setRazorpayOrderId(order.get("id"));
        entity.setAmount(amount);
        entity.setCurrency("INR");
        entity.setStatus("CREATED");
        return orderRepository.save(entity);
    }

	@Override
	public void verifyPayment(PaymentVerificationRequest request) throws Exception 
	{
	    JSONObject attributes = new JSONObject();
	    attributes.put("razorpay_order_id", request.getRazorpay_order_id());
	    attributes.put("razorpay_payment_id", request.getRazorpay_payment_id());
	    attributes.put("razorpay_signature", request.getRazorpay_signature());

	    boolean isValid = Utils.verifyPaymentSignature(attributes, razorpaySecret);

	    if (!isValid)
	    {
	        throw new PaymentVerificationFailedException("Payment verification failed");
	    }

	    // If valid → save payment
	    Payment payment = new Payment();
	    payment.setRazorpayOrderId(request.getRazorpay_order_id());
	    payment.setRazorpayPaymentId(request.getRazorpay_payment_id());
	    payment.setSignature(request.getRazorpay_signature());
	    payment.setStatus("SUCCESS");
	    payment.setAmount(request.getAmount());
	    payment.setCurrency(request.getCurrency());
	    payment.setEventCreatorId(request.getEventCreatorId());
	    payment.setEvent(request.getEvent());
	    payment.setEventName(request.getEventName());
	    payment.setUserName(request.getUserName());
	    payment.setMobileNumber(request.getMobileNumber());
	    payment.setCreatedAt(LocalDateTime.now());

	    paymentRepository.save(payment);

	    // Update order status
	    OrderEntity order = orderRepository.findByRazorpayOrderId(request.getRazorpay_order_id());
	    if (order != null) 
	    {
	        order.setStatus("PAID");
	        orderRepository.save(order);
	    }
	    
	    walletService.updateWalletAmount(request.getEventCreatorId(), request.getAmount());
	    
	    
	}

	@Override
	public Page<EventPaymentUsersDetailsResponseDTO> eventPaidPaymentUsersData(Long eventId,int page, int size) 
	{
		Event event = eventRepository.findById(eventId).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Event with "+eventId+" is not found"));
		Pageable pageable = PageRequest.of(page, size,Sort.by("pId").ascending());
		Page<Payment> payment = paymentRepository.findByEventEventId(eventId,pageable);
		Page<EventPaymentUsersDetailsResponseDTO> eventPaymentUsersDetailsResponseDTO = EventPaymentUsersDetailsResponseDTO.fromEntityPage(payment);
		return eventPaymentUsersDetailsResponseDTO;
	}

	public Long getTotalPaymentAmount(Long eventId, Long eventCreatorId) 
	{
        Long totalEventPaidAmount = paymentRepository.getTotalAmountByEventAndCreator(eventId, eventCreatorId);
        return totalEventPaidAmount;
    }
	
	public Long getTotalAllEventsAmountByEventCreator(Long eventCreatorId) 
	{
        Long totalAmount = paymentRepository.getTotalAmountByEventCreator(eventCreatorId);
        return totalAmount;
    }

	@Override
	public BigDecimal getTotalSuccessAmount()
	{
		return paymentRepository.getTotalSuccessAmount();
	}


	

}
