package com.english.project.service;

import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;

import com.english.project.dto.CommentDto;
import com.english.project.dto.CommentWriteRequest;
import com.english.project.dto.LoginMember;
import com.english.project.dto.PostDto;
import com.english.project.exception.ForbiddenException;
import com.english.project.repository.CommentRepository;
import com.english.project.repository.PostRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final PostService postService; // 글 열람 규칙(canRead)을 재사용 하기 위함

    // 이 글에 댓글을 쓸 수 있는가? 댓글 작성 권한 확인 = 로그인했고, 그 글을 볼 수 있는가
    public boolean canComment(PostDto post, LoginMember member) {
        return member != null && postService.canRead(post, member);
    }

    // 이 댓글을 지울 수 있는가? 댓글 삭제 권한 = 댓글 작성자 또는 관리자
    public boolean canDelete(CommentDto comment, LoginMember member) {
        return member != null &&
                (Objects.equals(comment.getMemberId(), member.getId())
                        || postService.isAdmin(member));
    }

    // 댓글 목록. 각 댓글에 "지울 수 있는지"를 계산해서 담아 줌
    public List<CommentDto> findComments(Long postId, LoginMember member) {
        List<CommentDto> comments = commentRepository.findCommentsByPostId(postId);
        for (CommentDto comment : comments) {
            comment.setDeletable(canDelete(comment, member));
        }
        return comments;
    }

    public void addComment(Long postId, CommentWriteRequest form, LoginMember member) {
        PostDto post = postRepository.findPostById(postId);
        if (post == null) {
            throw new IllegalArgumentException("존재하지 않는 글입니다");
        }
        if (!canComment(post, member)) {
            throw new ForbiddenException("댓글을 작성할 권한이 없습니다");
        }
        String content = form.getContent() == null ? "" : form.getContent().trim();
        if (content.isBlank()) {
            throw new IllegalArgumentException("댓글 내용을 입력해주세요");
        }
        if (content.length() > 1000) {
            throw new IllegalArgumentException("댓글은 1000자 이하여야 합니다");
        }

        CommentDto comment = new CommentDto();
        comment.setPostId(postId); // 글 번호는 주소에서
        comment.setMemberId(member.getId()); // 작성자는 세션에서
        comment.setContent(content);
        commentRepository.insertComment(comment);
    }

    public void deleteComment(Long postId, Long commentId, LoginMember member) {
        CommentDto comment = commentRepository.findCommentById(commentId);

        // 댓글이 없거나, 주소의 글 번호와 이 댓글의 글이 다르면 "없는 댓글"로 취급
        if (comment == null || !Objects.equals(comment.getPostId(), postId)) {
            throw new IllegalArgumentException("존재하지 않는 댓글입니다");
        }
        if (!canDelete(comment, member)) {
            throw new ForbiddenException("댓글을 삭제할 권한이 없습니다");
        }
        commentRepository.deleteComment(commentId);
    }
}
