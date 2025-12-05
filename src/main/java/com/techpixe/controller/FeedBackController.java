package com.techpixe.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techpixe.dto.ApiResponse;
import com.techpixe.dto.FeedBackRequestDTO;
import com.techpixe.service.FeedBackService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/feedback")
@Tag(name="Feedback", description = "Feed back related API's")
public class FeedBackController 
{
	@Autowired
	private FeedBackService feedBackService;
	
	@PostMapping("/save/{eventCreatorId}")
	@Operation(summary = "Save Feedback for Event Creator",description = "Saves feedback provided by a user for a specific Event Creator identified by `eventCreatorId`.")
	public ResponseEntity<ApiResponse<Void>> addFeedBack(@PathVariable Long eventCreatorId, @Valid @RequestBody FeedBackRequestDTO feedBackRequestDTO)
	{
		feedBackService.addFeedBack(eventCreatorId,feedBackRequestDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(HttpStatus.CREATED.value(), "Feed back saved successfully", null));
	}
}
