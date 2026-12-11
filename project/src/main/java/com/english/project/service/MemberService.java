package com.english.project.service;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.english.project.dto.MemberDto;
import com.english.project.dto.SignupRequest;
import com.english.project.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder; // PasswordConfig에서 등록한 Bean

    // 값이 null이면 500 에러 코드가 나옴. 이를 막기 위해 입력값이 null일 경우 isBlank()로 막기 위함
    private String trimOrEmpty(String s) {
        return s == null ? "" : s.trim();
    }

    public void signup(SignupRequest form) {

        // 앞뒤 공백 제거
        String loginId = trimOrEmpty(form.getLoginId());
        String name = trimOrEmpty(form.getName());
        String email = trimOrEmpty(form.getEmail());

        // 입력값 검사 (브라우저 검사는 우회할 수 있어서 서버에서 다시 검사)
        if (loginId.isBlank() || name.isBlank() || email.isBlank()) {
            throw new IllegalArgumentException("모든 항목을 입력해 주세요");
        }
        if (form.getPassword().length() < 8) {
            throw new IllegalArgumentException("비밀번호는 8자 이상이어야 합니다");
        }
        if (!form.getPassword().equals(form.getPasswordConfirm())) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다");
        }

        // 중복 검사
        if (memberRepository.countByLoginId(loginId) > 0) {
            throw new IllegalArgumentException("이미 사용 중인 아이디입니다");
        }

        if (memberRepository.countByEmail(email) > 0) {
            throw new IllegalArgumentException("이미 가입된 이메일입니다");
        }

        // 저장할 회원 객체 만들기. 비밀번호는 암호화된 값이 들어감
        MemberDto member = new MemberDto();
        member.setLoginId(loginId);
        member.setPassword(passwordEncoder.encode(form.getPassword()));
        member.setName(name);
        member.setEmail(email);

        // 저장. 검사 직후 다른 사람이 같은 값으로 가입하면 DB의 UNIQUE가 막음
        try {
            memberRepository.insertMember(member);
        } catch (DuplicateKeyException e) {
            throw new IllegalArgumentException("이미 사용 중인 아이디 또는 이메일입니다");
        }
    }
}
