package com.english.project.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.english.project.dto.LectureDto;
import com.english.project.repository.LectureRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LectureService {

    private final LectureRepository lectureRepository;

    public List<LectureDto> findLecturesByCourseId(Long courseId) {
        return lectureRepository.findLecturesByCourseId(courseId);
    }
}
