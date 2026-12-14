package com.english.project.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CommentDto {
    private Long id;
    private Long postId;
    private Long memberId;
    private String writerName;
    private String content;
    private LocalDateTime createdAt;
    private boolean deletable; // DB 칼럼 아님
}
