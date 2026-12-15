package com.english.project.dto;

import java.util.HashMap;
import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
// 풀이 화면에서 들어오는 답
public class HomeworkSubmitRequest {
    // <문제 번호, 학생이 작성한 답>
    private Map<Long, String> answers = new HashMap<>();
}
