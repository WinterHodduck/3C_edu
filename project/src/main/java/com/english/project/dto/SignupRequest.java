package com.english.project.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
// 사용자가 회원 가입 시 개인 정보 입력 내용을 받기 위한 DTO
// @DATA를 작성하게 되면 그 안에 포함된 @ToString이 비밀번호를 평문으로 보여주기 때문에 사용하지 않음
public class SignupRequest {
    private String loginId;
    private String password;
    private String passwordConfirm;
    private String name;
    private String email;

}
