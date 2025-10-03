package com.microservices.feedback.feign;

import com.microservices.feedback.feedbackDTO.FeedBackDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient("COMPANY-FEEDBACK-SERVICE")
public interface UserFeedbackInterface {

    @PostMapping("/createfeedback")
    public ResponseEntity<String> createFeedBacks(@RequestBody FeedBackDTO feedBackDTO);
}
