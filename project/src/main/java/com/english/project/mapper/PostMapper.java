package com.english.project.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.english.project.dto.PostDto;

@Mapper
public interface PostMapper {

    public List<PostDto> findRecentNotices();

    public List<PostDto> findBestPosts();

    public List<PostDto> findPostsByType(String type);

    public PostDto findPostById(Long id);

    public int increaseViewCount(Long id);
}
