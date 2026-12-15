package com.english.project.dto;

import lombok.Data;

@Data
public class HomeworkSummary {
    private Long lectureId;
    private String title;
    private int lectureOrder;
    private int questionCount;
    private Integer latestScore;
}
