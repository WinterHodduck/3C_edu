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
import com.english.project.dto.PostWriteRequest;
import com.english.project.exception.ForbiddenException;
import com.english.project.service.PostService;

import lombok.RequiredArgsConstructor;


@Controller
@RequiredArgsConstructor
public class BoardController {

    private final PostService postService;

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
    public String postDetail(@PathVariable(name = "id") Long id, Model model) {

        // 조회수를 올리고 글을 가져옴. 글이 없으면 null
        PostDto post = postService.getPostDetail(id);
        if (post == null) {
            return "redirect:/board";
        }
        model.addAttribute("post", post);
        return "board-detail";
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
        @SessionAttribute(name="loginMember", required = false) LoginMember loginMember,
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
        try{
            Long postId = postService.createPost(form, loginMember);
            return "redirect:/board/" + postId;     // 방금 쓴 글 상세로 이동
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
