package com.english.project.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.english.project.dto.WordDto;

@Mapper
public interface WordMapper {
    List<WordDto> findWordsByDay (int day);
}
