package com.english.project.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class LectureDto {

    private Long id;
    private Long courseId;
    private String title;
    private String description;
    private int lectureOrder;
    private String videoUrl;
    private LocalDateTime createdAt;
    private boolean completed; // DB 컬럼 아님. 쿼리에서 계산해서 채우는 값
}
