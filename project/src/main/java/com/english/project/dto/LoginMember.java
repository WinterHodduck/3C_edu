package com.english.project.dto;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginMember implements Serializable {
    private Long id;
    private String loginId;
    private String name;
    private String role;
}
