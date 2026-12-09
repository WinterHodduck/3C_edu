package com.english.project.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

import org.springframework.stereotype.Service;

import com.english.project.dto.PostDto;
import com.english.project.repository.PostRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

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
}
