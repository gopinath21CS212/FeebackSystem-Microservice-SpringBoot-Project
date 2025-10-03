package com.microservices.feedback.service;


import com.microservices.feedback.feedbackDTO.FeedBackDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;


public interface FeedBackService {
    ResponseEntity<String> createFeedBack(FeedBackDTO feedbacks);
    ResponseEntity<List<FeedBackDTO>> getAllFeedback();
}
