package com.english.project.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.english.project.dto.WordDto;
import com.english.project.mapper.WordMapper;

import lombok.RequiredArgsConstructor;

@Repository                 // 이 클래스는 데이터 접근 담당
@RequiredArgsConstructor    // final 필드를 채우는 생성자 자동 생성
public class WordRepository {
    public final WordMapper wordMapper;

    public List<WordDto> findByDay(int day){
        return wordMapper.findWordsByDay(day);
    }
}
