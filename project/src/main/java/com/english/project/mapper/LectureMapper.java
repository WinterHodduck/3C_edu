package com.english.project.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.english.project.dto.LectureDto;

@Mapper
public interface LectureMapper {

    public List<LectureDto> findLecturesByCourseId(Long courseId);
}
