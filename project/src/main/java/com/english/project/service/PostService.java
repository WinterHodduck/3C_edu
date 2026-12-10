package com.english.project.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.english.project.dto.PostDto;
import com.english.project.repository.PostRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    // 허용되는 게시판의 종류
    // static final을 통해서 변수의 값을 고정된 상수로 만드는데 이 때의 대상은 Set
    // String 자료형으로 구성된 Set의 구성 요소들은 of 메서드를 통해서 "NOTICE", "FREE", "INQUIRY"
    // 이거 3개만 가능하도록 제한. static final로 고정된 변수는 관례적으로 대문자로 쓴다
    private static final Set<String> BOARD_TYPES = Set.of("NOTICE", "FREE", "INQUIRY");

    public List<PostDto> findRecentNotices() {
        return postRepository.findRecentNotices();
    }

    public LocalDate getNextExamDate() {
        LocalDate nextTestDay = LocalDate.now().with(TemporalAdjusters.next(DayOfWeek.SATURDAY));
        return nextTestDay;
    }

    public List<PostDto> findBestPosts() {
        return postRepository.findBestPosts();
    }

    public List<PostDto> findPostsByType(String type) {
        return postRepository.findPostsByType(type);
    }

    // 규칙 1: 이 type이 허용되는 게시판 종류인가?
    // boolean 타입이기 때문에 return값은 오직 true, false만 가능
    // BOARD_TYPES 변수가 type 변수값을 포함하고 있는지의 여부 확인
    public boolean isValidBoardType(String type) {
        return BOARD_TYPES.contains(type);
    }

    // 규칙 2: type 코드를 화면에 보여줄 한글 이름으로 바꾸기
    // type 변수값을 각각의 상황에 따라 한글 이름으로 변경
    // 아래의 3가지 경우 중 어떠한 경우에도 해당하지 않을 때에는 예외 객체 발생
    public String getBoardName(String type) {
        return switch (type) {
            case "NOTICE" -> "공지사항";
            case "FREE" -> "자유게시판";
            case "INQUIRY" -> "문의게시판";
            default -> throw new IllegalArgumentException("알 수 없는 게시판 종류: " + type);
        };
    }

    public PostDto getPostDetail(Long id) {
        int updatedRows = postRepository.increaseViewCount(id);
        if (updatedRows == 0) {
            return null;
        }
        return postRepository.findPostById(id);
    }
}
