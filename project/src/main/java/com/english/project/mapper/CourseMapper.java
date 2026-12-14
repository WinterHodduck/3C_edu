package com.english.project.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.english.project.dto.CourseDto;

@Mapper
public interface CourseMapper {
    public CourseDto findCourseById(Long id);
}
