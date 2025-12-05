package com.techpixe.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.techpixe.dto.FeedBackRequestDTO;
import com.techpixe.entity.EventCreater;
import com.techpixe.entity.Feedback;
import com.techpixe.exception.UserNotFoundException;
import com.techpixe.repository.EventCreatorRepository;
import com.techpixe.repository.FeedBackRepository;
import com.techpixe.service.FeedBackService;

@Service
public class FeedBackServiceImpl implements FeedBackService
{
	@Autowired
	private FeedBackRepository feedBackRepository;
	
	@Autowired
	private EventCreatorRepository eventCreatorRepository;

	@Override
	public void addFeedBack(Long eventCreatorId,FeedBackRequestDTO feedBackRequestDTO)
	{
		EventCreater eventCreater = eventCreatorRepository.findById(eventCreatorId).orElseThrow(()-> new UserNotFoundException("User not found"));
		
		Feedback feedback = new Feedback();
		feedback.setFullName(feedBackRequestDTO.getFullName());
		feedback.setEmail(feedBackRequestDTO.getEmail());
		feedback.setMessage(feedBackRequestDTO.getMessage());
		feedback.setEventCreater(eventCreater);
		feedBackRepository.save(feedback);
	}

}
