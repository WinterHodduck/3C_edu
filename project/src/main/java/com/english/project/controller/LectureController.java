package com.english.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.english.project.dto.CourseDto;
import com.english.project.dto.LectureDetail;
import com.english.project.dto.LoginMember;
import com.english.project.exception.ForbiddenException;
import com.english.project.service.LectureService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class LectureController {

    private final LectureService lectureService;

    // 강의 목록 - 누구나
    @GetMapping("/lectures")
    public String lectureList(
            @RequestParam(name = "course", defaultValue = "1") Long courseId,
            @SessionAttribute(name = "loginMember", required = false) LoginMember loginMember,
            Model model) {

        CourseDto course = lectureService.findCourse(courseId);
        if (course == null) {
            return "redirect:/";
        }
        model.addAttribute("course", course);
        model.addAttribute("lectures", lectureService.findLectures(courseId, loginMember));
        return "lectures";

    }

    // 강의 시청
    @GetMapping("/lectures/{id}")
    public String lectureDetail(
            @PathVariable(name = "id") Long id,
            @SessionAttribute(name = "loginMember", required = false) LoginMember loginMember,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (loginMember == null) {
            redirectAttributes.addFlashAttribute("loginError", "강의 시청에는 로그인이 필요합니다");
            return "redirect:/";
        }
        LectureDetail detail = lectureService.getLectureDetail(id, loginMember);
        if (detail == null) {
            return "redirect:/lectures";
        }
        model.addAttribute("detail", detail);
        return "lecture-detail";
    }

    // 수강 완료
    @PostMapping("/lectures/{id}/complete")
    public String complete(
            @PathVariable(name = "id") Long id,
            @SessionAttribute(name = "loginMember", required = false) LoginMember loginMember,
            RedirectAttributes redirectAttributes) {

        if (loginMember == null) {
            redirectAttributes.addFlashAttribute("loginError", "로그인이 필요합니다");
            return "redirect:/";
        }
        try {
            lectureService.completeLecture(id, loginMember);
        } catch (ForbiddenException | IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("message", e.getMessage());
        }
        return "redirect:/lectures/" + id;
    }

}
