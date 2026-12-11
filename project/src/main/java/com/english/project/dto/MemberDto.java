package com.english.project.dto;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.ToString;

@Data
public class MemberDto {

    private Long id;
    private String loginId;

    // 비밀번호 해시를 보여주지 않기 위함
    @ToString.Exclude
    private String password;

    private String name;
    private String email;
    private String role;
    private LocalDateTime createdAt;
}
