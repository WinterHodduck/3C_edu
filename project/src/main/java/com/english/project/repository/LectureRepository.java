package com.english.project.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.english.project.dto.LectureDto;
import com.english.project.mapper.LectureMapper;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class LectureRepository {

    private final LectureMapper lectureMapper;

    public List<LectureDto> findLecturesByCourseId(Long courseId) {
        return lectureMapper.findLecturesByCourseId(courseId);
    }
}
