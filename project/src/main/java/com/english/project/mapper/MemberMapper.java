package com.english.project.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.english.project.dto.MemberDto;

@Mapper
public interface MemberMapper {
    int countByLoginId(String loginId); // 아이디 중복 확인

    int countByEmail(String email); // 이메일 중복 확인

    int insertMember(MemberDto member); // 회원 저장, 저장된 행 수 반환

    MemberDto findByLoginId(String loginId); // 로그인용: 조회
}
