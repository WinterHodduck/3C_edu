package com.english.project.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
// 문제 하나의 채점 결과
public class HomeworkResultItem {
    private String sentence;
    private String myAnswer;
    private String correctAnswer;
    private String explanation;
    private boolean correct;
}
