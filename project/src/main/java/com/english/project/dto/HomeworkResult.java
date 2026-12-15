package com.english.project.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
// 채점 결과 전체
public class HomeworkResult {
    private Long lectureId;
    private String lectureTitle;
    private int score;
    private int correctCount;
    private int totalCount;
    private List<HomeworkResultItem> items;
}
