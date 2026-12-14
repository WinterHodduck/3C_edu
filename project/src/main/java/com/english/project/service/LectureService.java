package com.english.project.service;

import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;

import com.english.project.dto.CourseDto;
import com.english.project.dto.LectureDetail;
import com.english.project.dto.LectureDto;
import com.english.project.dto.LoginMember;
import com.english.project.exception.ForbiddenException;
import com.english.project.repository.CourseRepository;
import com.english.project.repository.LectureRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LectureService {

    private final LectureRepository lectureRepository;
    private final CourseRepository courseRepository;

    public List<LectureDto> findLecturesByCourseId(Long courseId) {
        return lectureRepository.findLecturesByCourseId(courseId);
    }

    public CourseDto findCourse(Long courseId) {
        return courseRepository.findCourseById(courseId);
    }

    // 강의 목록. 로그인했으면 완료 표시까지, 아니면 기본 목록만
    public List<LectureDto> findLectures(Long courseId, LoginMember member) {
        if (member == null) {
            return lectureRepository.findLecturesByCourseId(courseId);
        }
        return lectureRepository.findLecturesWithProgress(courseId, member.getId());
    }

    // 시청 화면에 필요한 정보. 없는 강의면 null
    public LectureDetail getLectureDetail(Long lectureId, LoginMember member) {
        if (member == null) {
            throw new ForbiddenException("로그인이 필요합니다"); // 회원만 시청 가능
        }
        LectureDto lecture = lectureRepository.findLectureById(lectureId);
        if (lecture == null) {
            return null;
        }

        // 현재 위치를 찾아 이전 + 다음 강의 표시
        List<LectureDto> lectures = lectureRepository.findLecturesWithProgress(lecture.getCourseId(), member.getId());

        LectureDetail detail = new LectureDetail();
        detail.setLecture(lecture);

        for (int i = 0; i < lectures.size(); i++) {
            if (Objects.equals(lectures.get(i).getId(), lectureId)) {
                detail.setCompleted(lectures.get(i).isCompleted());
                if (i > 0) {
                    detail.setPrev(lectures.get(i - 1));
                }
                if (i < lectures.size() - 1) {
                    detail.setNext(lectures.get(i + 1));
                }
                break;
            }
        }
        return detail;
    }

    public void completeLecture(Long lectureId, LoginMember member) {
        if (member == null) {
            throw new ForbiddenException("로그인이 필요합니다");
        }
        if (lectureRepository.findLectureById(lectureId) == null) {
            throw new IllegalArgumentException("존재하지 않는 강의입니다");
        }
        lectureRepository.completeLecture(member.getId(), lectureId);
    }
}
