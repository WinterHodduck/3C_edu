package com.english.project.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.english.project.dto.CommentDto;
import com.english.project.mapper.CommentMapper;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class CommentRepository {

    private final CommentMapper commentMapper;

    public List<CommentDto> findCommentsByPostId(Long postId) {
        return commentMapper.findCommentsByPostId(postId);
    }

    public CommentDto findCommentById(Long id) {
        return commentMapper.findCommentById(id);
    }

    public int insertComment(CommentDto comment) {
        return commentMapper.insertComment(comment);
    }

    public int deleteComment(Long id) {
        return commentMapper.deleteComment(id);
    }
}
