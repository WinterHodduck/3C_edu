package com.english.project.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.english.project.dto.WordDto;
import com.english.project.repository.WordRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WordService {
    private final WordRepository wordRepository;

    public List<WordDto> getWords(int day) {
        return wordRepository.findByDay(day);
    }
}
