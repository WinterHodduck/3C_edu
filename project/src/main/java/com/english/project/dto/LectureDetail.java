package com.english.project.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LectureDetail {
    private LectureDto lecture; // 현재 강의
    private LectureDto prev; // 이전 강의
    private LectureDto next; // 다음 강의
    private boolean completed; // 이 강의 완료 여부

}
