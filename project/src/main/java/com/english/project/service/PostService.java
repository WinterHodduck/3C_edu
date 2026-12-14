package com.english.project.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.english.project.dto.LoginMember;
import com.english.project.dto.PostDto;
import com.english.project.dto.PostUpdateRequest;
import com.english.project.dto.PostWriteRequest;
import com.english.project.exception.ForbiddenException;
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

    public PostDto getPostDetail(Long id, LoginMember loginMember) {
        PostDto post = postRepository.findPostById(id);
        if (post == null) {
            return null;
        }
        if (!canRead((post), loginMember)) {
            throw new ForbiddenException("열람 권한이 없습니다");
        }
        postRepository.increaseViewCount(id);
        return postRepository.findPostById(id);
    }

    // 이 회원이 이 게시판에 글을 쓸 수 있는가? (화면 표시와 저장 시 같은 규칙을 쓰기 위한 메서드)
    public boolean canWrite(String type, LoginMember loginMember) {
        if (loginMember == null) {
            return false; // 로그인하지 않음
        }
        if ("NOTICE".equals(type)) {
            return "ADMIN".equals(loginMember.getRole()); // 공지는 관리자만 가능
        }
        return true; // 자유,문의 게시판은 로그인한 회원 누구나 작성 가능
    }

    // 글 저장, 저장된 글의 번호를 반환
    public Long createPost(PostWriteRequest form, LoginMember loginMember) {

        // null 방어
        String type = form.getType() == null ? "" : form.getType();
        String title = form.getTitle() == null ? "" : form.getTitle().trim();
        String content = form.getContent() == null ? "" : form.getContent().trim();

        // 게시판 종류 확인
        if (!isValidBoardType(type)) {
            throw new IllegalArgumentException("올바르지 않은 게시판입니다");
        }

        // 권한 확인
        if (!canWrite(type, loginMember)) {
            throw new ForbiddenException("글을 작성할 권한이 없습니다");
        }

        // 입력값 검사
        validatePostFields(title, content);

        // 저장할 객체 만들기. 작성자는 폼이 아니라 세션의 로그인 정보에서 가져옴
        PostDto post = new PostDto();
        post.setMemberId(loginMember.getId());
        post.setType(type);
        post.setTitle(title);
        post.setContent(content);

        postRepository.insertPost(post);
        return post.getId(); // useGeneratedKeys 덕분에 새 글 번호가 들어가 있음
    }

    public boolean isAdmin(LoginMember member) {
        return member != null && "ADMIN".equals(member.getRole());
    }

    private boolean isAuthor(PostDto post, LoginMember member) {
        // Long은 객체라서 == 가 아니라 Objects.equals로 비교
        return member != null && Objects.equals(post.getMemberId(), member.getId());
    }

    public boolean canRead(PostDto post, LoginMember member) {
        if (!"INQUIRY".equals(post.getType())) {
            return true; // 공지 및 자유 게시판은 누구나 열람 가능
        }
        return isAdmin(member) || isAuthor(post, member); // 문의 게시판은 작성자와 관리자만 열람 가능
    }

    public boolean canEdit(PostDto post, LoginMember member) {
        return isAuthor(post, member);
    }

    public boolean canDelete(PostDto post, LoginMember member) {
        return isAuthor(post, member) || isAdmin(member);
    }

    // 입력값 검사: createPost와 updatePost가 함께 쓰도록 분리
    private void validatePostFields(String title, String content) {
        if (title.isBlank() || content.isBlank()) {
            throw new IllegalArgumentException("제목과 내용을 입력해주세요");
        }
        if (title.length() > 100) {
            throw new IllegalArgumentException("제목은 100자 이하여야 합니다");
        }
        if (content.length() > 5000) {
            throw new IllegalArgumentException("내용은 5000자 이하여야 합니다");
        }
    }

    // 수정 화면에 보여줄 글, 조회수는 올리지 않음
    public PostDto getPostForEdit(Long id, LoginMember loginMember) {
        PostDto post = postRepository.findPostById(id);
        if (post == null) {
            return null;
        }
        if (!canEdit(post, loginMember)) {
            throw new ForbiddenException("수정 권한이 없습니다");
        }
        return post;
    }

    public void updatePost(Long id, PostUpdateRequest form, LoginMember loginMember) {
        PostDto post = postRepository.findPostById(id);
        if (post == null) {
            throw new IllegalArgumentException("존재하지 않는 글입니다");
        }
        if (!canEdit(post, loginMember)) { // 권한 확인을 입력 검사보다 먼저 실시
            throw new ForbiddenException("수정 권한이 없습니다");
        }

        String title = form.getTitle() == null ? "" : form.getTitle().trim();
        String content = form.getContent() == null ? "" : form.getContent().trim();
        validatePostFields(title, content);

        PostDto updated = new PostDto();
        updated.setId(id); // 글 번호는 폼이 아니라 주소(id)에서 온 값
        updated.setTitle(title);
        updated.setContent(content);
        postRepository.updatePost(updated);
    }

    // 삭제 후 목록으로 돌아갈 수 있게 삭제된 글의 게시판 종류를 반환
    public String deletePost(Long id, LoginMember loginMember) {
        PostDto post = postRepository.findPostById(id);
        if (post == null) {
            throw new IllegalArgumentException("존재하지 않는 글입니다");
        }
        if (!canDelete(post, loginMember)) {
            throw new ForbiddenException("삭제 권한이 없습니다");
        }
        postRepository.deletePost(id);
        return post.getType();
    }
}
