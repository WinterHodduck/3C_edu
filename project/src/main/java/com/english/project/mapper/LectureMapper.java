package com.english.project.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.english.project.dto.LectureDto;

@Mapper
public interface LectureMapper {

    public List<LectureDto> findLecturesByCourseId(Long courseId);

    public LectureDto findLectureById(Long id); // 강의 한개

    // 매개변수가 둘 이상이라 @Param으로 이름을 직접 붙임
    List<LectureDto> findLecturesWithProgress(@Param("courseId") Long courseId,
            @Param("memberId") Long memberId);

    int completeLecture(@Param("memberId") Long memberId,
            @Param("lectureId") Long lectureId);
}
