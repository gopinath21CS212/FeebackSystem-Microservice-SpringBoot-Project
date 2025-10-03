package com.microservices.feedback.service;

import com.microservices.feedback.entity.FeedBack;
import com.microservices.feedback.excptionhandler.UserException;
import com.microservices.feedback.feedbackDTO.FeedBackDTO;
import com.microservices.feedback.repository.FeedBackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FeedBackServiceImple implements FeedBackService {

    @Autowired
    private FeedBackRepository feedBackRepository;

    @Override
    public ResponseEntity<String> createFeedBack(FeedBackDTO feedbackDTO) {
        FeedBack feedback = new FeedBack();
        feedback.setFeedback(feedbackDTO.getFeedback());
        feedback.setRating(feedbackDTO.getRating());
        feedBackRepository.save(feedback);
        return new ResponseEntity<>("Created Successfully" , HttpStatus.OK);

    }

    @Override
    public ResponseEntity<List<FeedBackDTO>> getAllFeedback(){
        List<FeedBack> feedbacks =  feedBackRepository.findAll();
        List<FeedBackDTO> feedbackDTOS = new ArrayList<>();
        for(FeedBack feedback : feedbacks){
                feedbackDTOS.add(FeedBackDTO.builder().feedback(feedback.getFeedback()).rating(feedback.getRating()).build());
        }
        if(feedbackDTOS.isEmpty()){
            new UserException("No feedback found");
        }
        return new ResponseEntity<>(feedbackDTOS, HttpStatus.OK);
    }
}
