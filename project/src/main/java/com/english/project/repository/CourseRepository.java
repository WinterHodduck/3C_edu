package com.english.project.repository;

import org.springframework.stereotype.Repository;

import com.english.project.dto.CourseDto;
import com.english.project.mapper.CourseMapper;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class CourseRepository {

    private final CourseMapper courseMapper;

    public CourseDto findCourseById(Long id) {
        return courseMapper.findCourseById(id);
    }
}
