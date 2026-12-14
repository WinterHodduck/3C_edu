package com.english.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.english.project.dto.LoginMember;
import com.english.project.dto.PostDto;
import com.english.project.dto.PostUpdateRequest;
import com.english.project.dto.PostWriteRequest;
import com.english.project.exception.ForbiddenException;
import com.english.project.service.CommentService;
import com.english.project.service.PostService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class BoardController {

    private final PostService postService;
    private final CommentService commentService;

    @GetMapping("/board")
    public String postlist(@RequestParam(defaultValue = "FREE", name = "type") String type, Model model) {

        // 허용되지 않는 type이라면 자유게시판으로 돌려보냄
        if (!postService.isValidBoardType(type)) {
            return "redirect:/board?type=FREE";
        }

        // 화면에 전달할 Model 값 모음
        model.addAttribute("type", type);
        model.addAttribute("boardName", postService.getBoardName(type));
        model.addAttribute("posts", postService.findPostsByType(type));

        return "board";
    }

    @GetMapping("/board/{id}")
    public String postDetail(
            @PathVariable(name = "id") Long id,
            @SessionAttribute(name = "loginMember", required = false) LoginMember loginMember,
            Model model,
            RedirectAttributes redirectAttributes) {

        PostDto post;
        try {
            post = postService.getPostDetail(id, loginMember);
        } catch (ForbiddenException e) {
            redirectAttributes.addFlashAttribute("message", e.getMessage());
            return "redirect:/board?type=INQUIRY"; // 현재 열람 제한이 있는 게시판은 문의뿐
        }
        if (post == null) {
            return "redirect:/board";
        }

        model.addAttribute("post", post);
        // 버튼을 보일지는 Service의 규칙으로 정해서 화면에 전달(규칙을 한 곳에 둠)
        model.addAttribute("canEdit", postService.canEdit(post, loginMember));
        model.addAttribute("canDelete", postService.canDelete(post, loginMember));
        model.addAttribute("comments", commentService.findComments(id, loginMember));
        model.addAttribute("canComment", commentService.canComment(post, loginMember));
        return "board-detail";
    }

    // 수정 화면
    @GetMapping("/board/{id}/edit")
    public String editForm(
            @PathVariable(name = "id") Long id,
            @SessionAttribute(name = "loginMember", required = false) LoginMember loginMember,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (loginMember == null) {
            redirectAttributes.addFlashAttribute("loginError", "로그인이 필요합니다");
            return "redirect:/";
        }
        try {
            PostDto post = postService.getPostForEdit(id, loginMember);
            if (post == null) {
                return "redirect:/board";
            }
            // 폼에 미리 채울 내용
            PostUpdateRequest form = new PostUpdateRequest();
            form.setTitle(post.getTitle());
            form.setContent(post.getContent());
            model.addAttribute("form", form);
            model.addAttribute("postId", id);
            return "board-edit";
        } catch (ForbiddenException e) {
            redirectAttributes.addFlashAttribute("message", e.getCause());
            return "redirect:/board/" + id;
        }
    }

    // 수정 저장
    @PostMapping("/board/{id}/edit")
    public String edit(
            @PathVariable(name = "id") Long id,
            @ModelAttribute("form") PostUpdateRequest form,
            @SessionAttribute(name = "loginMember", required = false) LoginMember loginMember,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (loginMember == null) {
            redirectAttributes.addFlashAttribute("loginError", "로그인이 필요합니다");
            return "redirect:/";
        }
        try {
            postService.updatePost(id, form, loginMember);
            return "redirect:/board/" + id;
        } catch (ForbiddenException e) {
            redirectAttributes.addFlashAttribute("message", e.getMessage());
            return "redirect:/board/" + id;
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage()); // 입력값은 form이 Model에 있어서 유지
            model.addAttribute("postId", id);
            return "board-edit";
        }
    }

    // 삭제
    @PostMapping("/board/{id}/delete")
    public String delete(
            @PathVariable(name = "id") Long id,
            @SessionAttribute(name = "loginMember", required = false) LoginMember loginMember,
            RedirectAttributes redirectAttributes) {

        if (loginMember == null) {
            redirectAttributes.addFlashAttribute("loginError", "로그인이 필요합니다");
            return "redirect:/";
        }
        try {
            String type = postService.deletePost(id, loginMember);
            return "redirect:/board?type=" + type;
        } catch (ForbiddenException e) {
            redirectAttributes.addFlashAttribute("message", e.getMessage());
            return "redirect:/board/" + id;
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("message", e.getMessage());
            return "redirect:/board";
        }
    }

    @GetMapping("/board/write")
    public String writeForm(
            @RequestParam(name = "type", defaultValue = "FREE") String type,
            @SessionAttribute(name = "loginMember", required = false) LoginMember loginMember,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (loginMember == null) { // 로그인하지 않았으면 메인 화면으로 이동
            redirectAttributes.addFlashAttribute("loginError", "로그인이 필요합니다");
            return "redirect:/";
        }
        if (!postService.isValidBoardType(type)) {
            return "redirect:/board?type=FREE";
        }
        if (!postService.canWrite(type, loginMember)) { // 로그인은 했지만 권한 없음
            redirectAttributes.addFlashAttribute("message", "글을 작성할 권한이 없습니다");
            return "redirect:/board?type=" + type;
        }

        model.addAttribute("type", type);
        model.addAttribute("boardName", postService.getBoardName(type));
        return "board-write";
    }

    // 글 저장
    @PostMapping("/board/write")
    public String write(
            @ModelAttribute PostWriteRequest form,
            @SessionAttribute(name = "loginMember", required = false) LoginMember loginMember,
            Model model,
            RedirectAttributes redirectAttributes) {
        if (loginMember == null) {
            redirectAttributes.addFlashAttribute("loginError", "로그인이 필요합니다");
            return "redirect:/";
        }
        String type = form.getType();
        if (type == null || !postService.isValidBoardType(type)) {
            return "redirect:/board?type=FREE";
        }
        try {
            Long postId = postService.createPost(form, loginMember);
            return "redirect:/board/" + postId; // 방금 쓴 글 상세로 이동
        } catch (ForbiddenException e) {
            redirectAttributes.addFlashAttribute("message", e.getMessage());
            return "redirect:/board?type=" + type;
        } catch (IllegalArgumentException e) {
            // 입력 오류: 쓰던 내용을 유지한 채 글쓰기 화면을 다시 보여줌
            model.addAttribute("error", e.getMessage());
            model.addAttribute("type", type);
            model.addAttribute("boardName", postService.getBoardName(type));
            return "board-write";
        }
    }

}
