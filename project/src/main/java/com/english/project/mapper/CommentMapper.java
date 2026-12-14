package com.english.project.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.english.project.dto.CommentDto;

@Mapper
public interface CommentMapper {
    List<CommentDto> findCommentsByPostId(Long postId); // 한 글의 댓글 목록

    CommentDto findCommentById(Long id); // 댓글 한개 (없으면 null)

    int insertComment(CommentDto comment); // 댓글 저장

    int deleteComment(Long id); // 댓글 삭제

}
