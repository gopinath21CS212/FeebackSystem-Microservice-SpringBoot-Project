package com.microservices.feedback.controller;

import com.microservices.feedback.feedbackDTO.FeedBackDTO;
import com.microservices.feedback.service.FeedBackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class FeedBackController {

    @Autowired
    FeedBackService feedBackService;

    @PostMapping("/createfeedback")
    public ResponseEntity<String> createFeedBacks(@RequestBody FeedBackDTO feedbackDTO) {
        return feedBackService.createFeedBack(feedbackDTO);
    }

    @GetMapping("/getallfeedback")
    public ResponseEntity<List<FeedBackDTO>> getAllFeedBacks() {
        return feedBackService.getAllFeedback();
    }
}
