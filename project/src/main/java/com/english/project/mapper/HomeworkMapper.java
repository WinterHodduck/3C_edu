package com.english.project.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.english.project.dto.HomeworkQuestionDto;
import com.english.project.dto.HomeworkSummary;

@Mapper
public interface HomeworkMapper {
    // 정답 및 해설은 제외
    List<HomeworkQuestionDto> findQuestionsForSolving(Long lectureId);

    // 채점용
    List<HomeworkQuestionDto> findQuestionsWithAnswers(Long lectureId);

    int insertSubmission(@Param("memberId") Long memberId,
            @Param("lectureId") Long lectureId,
            @Param("score") int score);

    List<HomeworkSummary> findHomeworkSummaries(@Param("courseId") Long courseId,
            @Param("memberId") Long memberId);
}
