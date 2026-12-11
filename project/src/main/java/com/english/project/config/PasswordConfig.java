package com.english.project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration // 설정용 클래스임을 알려주는 표시. 스프링이 처음 시작할 때 읽음
public class PasswordConfig {

    @Bean // 이 메서드가 돌려주는 객체를 Spring이 Bean으로 등록
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
