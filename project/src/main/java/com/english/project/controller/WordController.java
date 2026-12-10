package com.english.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.english.project.service.WordService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class WordController {

    private final WordService wordService;

    @GetMapping("/words")
    public String words(@RequestParam(defaultValue = "1", name = "day") int day, Model model) {
        model.addAttribute("wordDay", day);
        model.addAttribute("words", wordService.getWords(day));
        return "words";
    }
}
