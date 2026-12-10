package com.english.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.english.project.dto.PostDto;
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

}
