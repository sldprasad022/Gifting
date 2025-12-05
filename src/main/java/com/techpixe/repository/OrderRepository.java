package com.techpixe.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.techpixe.entity.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity, Long>
{
	OrderEntity findByRazorpayOrderId(String razorpayOrderId);
}
