package com.microservices.feedback.service;

import com.microservices.feedback.feedbackDTO.FeedBackDTO;
import com.microservices.feedback.feign.UserFeedbackInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

@Service
@RestController
public class UserFeedbackImplementation implements UserFeedbackInterface {

    @Autowired
    private UserFeedbackInterface feedbackInterface;

    @Override
    @PostMapping("/createfeedback")
    public ResponseEntity<String> createFeedBacks(@RequestBody FeedBackDTO feedBackDTO){
        ResponseEntity<String> response = feedbackInterface.createFeedBacks(feedBackDTO);
        return response;
    }

}
