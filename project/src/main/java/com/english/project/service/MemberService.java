package com.english.project.service;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.english.project.dto.LoginMember;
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
      String password = form.getPassword() == null ? "" : form.getPassword();

      // 입력값 검사 (브라우저 검사는 우회할 수 있어서 서버에서 다시 검사)
      if (loginId.isBlank() || name.isBlank() || email.isBlank()) {
        throw new IllegalArgumentException("모든 항목을 입력해 주세요");
      }
      if (password.length() < 8) {
        throw new IllegalArgumentException("비밀번호는 8자 이상이어야 합니다");
      }
      if (!password.equals(form.getPasswordConfirm())) {
        throw new IllegalArgumentException("비밀번호가 일치하지 않습니다");
      }

      // 아이디, 이름 30자 / 이메일 100자 / 비밀번호 50자 상한 검사
      if (loginId.length() > 30) {
        throw new IllegalArgumentException("아이디는 30자를 초과할 수 없습니다");
      }

      if (name.length() > 30) {
        throw new IllegalArgumentException("이름은 30자를 초과할 수 없습니다");
      }

      if (email.length() > 100) {
        throw new IllegalArgumentException("이메일은 100자를 초과할 수 없습니다");
      }

      if (password.length() > 50) {
        throw new IllegalArgumentException("비밀번호는 50자를 초과할 수 없습니다");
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
      member.setPassword(passwordEncoder.encode(password));
      member.setName(name);
      member.setEmail(email);

      // 저장. 검사 직후 다른 사람이 같은 값으로 가입하면 DB의 UNIQUE가 막음
      try {
        memberRepository.insertMember(member);
      } catch (DuplicateKeyException e) {
        throw new IllegalArgumentException("이미 사용 중인 아이디 또는 이메일입니다");
      }
    }
    
    public LoginMember login(String loginId, String password) {
      
      String id = trimOrEmpty(loginId);
      String rawPassword = password == null ? "" : password;

      // 아이디로 회원 조회
      MemberDto member = memberRepository.findByLoginId((id));

      // 회원이 없거나 비밀번호가 맞지 않으면 같은 문구로 거절
      if (member == null || !passwordEncoder.matches(rawPassword, member.getPassword())) {
        throw new IllegalArgumentException("아이디 또는 비밀번호가 올바르지 않습니다");
      }

      // 세션에 담을 최소 정보 옮겨 담기 (비밀번호 해시는 제외)
      LoginMember loginMember = new LoginMember();
      loginMember.setId(member.getId());
      loginMember.setLoginId(member.getLoginId());
      loginMember.setName(member.getName());
      loginMember.setRole(member.getRole());
      return loginMember;
    }
}
