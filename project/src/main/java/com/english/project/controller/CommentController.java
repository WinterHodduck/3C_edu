package com.english.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.english.project.dto.CommentWriteRequest;
import com.english.project.dto.LoginMember;
import com.english.project.exception.ForbiddenException;
import com.english.project.service.CommentService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    // 댓글 등록
    @PostMapping("/board/{postId}/comments")
    public String add(
            @PathVariable(name = "postId") Long postId,
            @ModelAttribute CommentWriteRequest form,
            @SessionAttribute(name = "loginMember", required = false) LoginMember loginMember,
            RedirectAttributes redirectAttributes) {
        if (loginMember == null) {
            redirectAttributes.addFlashAttribute("loginError", "로그인이 필요합니다");
            return "redirect:/";
        }
        try {
            commentService.addComment(postId, form, loginMember);
        } catch (ForbiddenException | IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("message", e.getMessage());
        }
        return "redirect:/board/" + postId;
    }

    // 댓글 삭제
    @PostMapping("/board/{postId}/comments/{commentId}/delete")
    public String delete(
            @PathVariable(name = "postId") Long postId,
            @PathVariable(name = "commentId") Long commentId,
            @SessionAttribute(name = "loginMember", required = false) LoginMember loginMember,
            RedirectAttributes redirectAttributes) {

        if (loginMember == null) {
            redirectAttributes.addFlashAttribute("loginError", "로그인이 필요합니다");
            return "redirect:/";
        }
        try {
            commentService.deleteComment(postId, commentId, loginMember);
        } catch (ForbiddenException | IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("message", e.getMessage());
        }
        return "redirect:/board/" + postId;
    }

}
