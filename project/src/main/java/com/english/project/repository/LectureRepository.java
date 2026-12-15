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

    public LectureDto findLectureById(Long id) {
        return lectureMapper.findLectureById(id);
    }

    public List<LectureDto> findLecturesWithProgress(Long courseId, Long memberId) {
        return lectureMapper.findLecturesWithProgress(courseId, memberId);
    }

    public int completeLecture(Long memberId, Long lectureId) {
        return lectureMapper.completeLecture(memberId, lectureId);
    }
}
