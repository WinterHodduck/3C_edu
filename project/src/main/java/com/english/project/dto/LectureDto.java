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
}
