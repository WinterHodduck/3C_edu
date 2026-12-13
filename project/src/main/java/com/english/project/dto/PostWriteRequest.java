package com.english.project.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostWriteRequest {
    private String type;
    private String title;
    private String content;

}
