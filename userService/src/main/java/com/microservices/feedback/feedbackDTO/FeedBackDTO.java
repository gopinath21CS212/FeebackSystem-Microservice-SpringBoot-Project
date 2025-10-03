package com.microservices.feedback.feedbackDTO;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FeedBackDTO {
    private String feedback;
    private String rating;
}