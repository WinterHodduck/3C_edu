package com.english.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.english.project.dto.LoginMember;
import com.english.project.dto.LoginRequest;
import com.english.project.dto.SignupRequest;
import com.english.project.service.MemberService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    // 가입 화면 보여주기. Method: GET / url : /signup
    @GetMapping("/signup")
    public String signupForm() {
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@ModelAttribute SignupRequest form, Model model) {
        try {
            memberService.signup(form);
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "signup";
        }
        return "redirect:/";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute LoginRequest form, HttpServletRequest request,
            RedirectAttributes redirectAttributes) {
        try {
            LoginMember loginMember = memberService.login(form.getLoginId(), form.getPassword());
            HttpSession session = request.getSession(); // 세션을 가져옴 (없으면 새로 만듦)
            request.changeSessionId(); // 세션 번호를 바꿈 
            session.setAttribute("loginMember", loginMember); // 세션에 loginMember 라는 이름으로 저장                        
            return "redirect:/";
        } catch (IllegalArgumentException e) {
            // 실패: redirect 뒤에도 한번 남는 값(플래시)에 오류 문구를 담음
            redirectAttributes.addFlashAttribute("loginError", e.getMessage());
            return "redirect:/";
        }
    }
    
    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
    
}
