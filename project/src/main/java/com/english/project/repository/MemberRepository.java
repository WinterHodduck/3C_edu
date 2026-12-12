package com.english.project.repository;

import org.springframework.stereotype.Repository;

import com.english.project.dto.MemberDto;
import com.english.project.mapper.MemberMapper;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class MemberRepository {

    private final MemberMapper memberMapper;

    public int countByLoginId(String loginId) {
        return memberMapper.countByLoginId(loginId);
    }

    public int countByEmail(String email) {
        return memberMapper.countByEmail(email);
    }

    public int insertMember(MemberDto member) {
        return memberMapper.insertMember(member);
    }

    public MemberDto findByLoginId(String loginId) {
        return memberMapper.findByLoginId(loginId);    // 아이디로 회원 조회(로그인 비밀번호 비교용)
    }
}
