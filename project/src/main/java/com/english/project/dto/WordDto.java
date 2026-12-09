package com.english.project.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class WordDto {
    private Long id;
    private int day;
    private String english;
    private String meaning;
    private String partOfSpeech;
    private String exampleSentence;
}
