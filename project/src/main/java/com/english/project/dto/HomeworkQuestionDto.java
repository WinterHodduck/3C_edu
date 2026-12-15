package com.english.project.dto;

import lombok.Data;

@Data
public class HomeworkQuestionDto {
    private Long id;
    private Long lectureId;
    private int questionOrder;
    private String sentence;
    private String answer;
    private String explanation;
}
