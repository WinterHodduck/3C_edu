package com.english.project.controller;

import com.english.project.service.LectureService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.english.project.service.PostService;
import com.english.project.service.WordService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MainController {

    private final LectureService lectureService;
    // 단어 조회를 맡길 Service. 이 객체는 Spring이 생성자로 넣어줌
    private final WordService wordService;
    private final PostService postService;

    // 사용자가 홈페이지로 접속을 하는 순간, 브라우저가 GET "/"을 요청하는 셈이 된다. 자바의 변수는 직접
    // html에서 보여줄 수 없기 때문에 화면에 전달할 값을 담는 객체인 Model을 사용하고, 이는 Spring이 만든다
    // day 라는 변수에 1이라는 값을 넣고, 그 변수 값을 wordDay라는 이름으로 model 객체에
    // 넣어주고, wordService 객체의 getWords 매서드에 day 변수를 인자값으로 보낸 결과물을 words 라는
    // 새로운 변수에 넣어준다. 위의 매서드를 통해서 전달된 값은 서비스, repository, mapper를 거쳐 DB로
    // 들어가 조회를 요청하게 되고 day 인자값에 맞는 단어들만 List로 돌아와 words라는 변수에 저장한다
    // 이 때 List 안에 들어가는 값의 자료형은 WordDto이다. 이 단어 배열은 start 매서드가 리턴한
    // index.html 파일에서 Thymeleaf가 th 문법을 사용해서 만든 ${words} 변수를 찾아 하나씩 채워
    // 값을 대입하게 되고, 이로 인해 사용자가 보는 화면에 나오는 것이다.

    @GetMapping("/")
    public String start(Model model) {
        int day = 1;
        Long courseId = 1L;
        model.addAttribute("wordDay", day);
        model.addAttribute("words", wordService.getWords(day));
        model.addAttribute("notices", postService.findRecentNotices());
        model.addAttribute("nextExam", postService.getNextExamDate());
        model.addAttribute("bestPosts", postService.findBestPosts());
        model.addAttribute("lectures", lectureService.findLecturesByCourseId(courseId));
        return "index";
    }

}
