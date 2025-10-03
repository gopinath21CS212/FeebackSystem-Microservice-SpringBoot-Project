package com.microservices.feedback;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class UserFeedbackService {

	public static void main(String[] args) {
		SpringApplication.run(UserFeedbackService.class, args);
	}

}
