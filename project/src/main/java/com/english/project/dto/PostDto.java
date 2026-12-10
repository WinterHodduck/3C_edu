package com.english.project.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class PostDto {
    private Long id;
    private Long memberId;
    private String writerName;
    private String type;
    private String title;
    private String content;
    private int viewCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
