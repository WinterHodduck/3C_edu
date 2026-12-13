package com.english.project.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.english.project.dto.LoginMember;
import com.english.project.dto.PostDto;
import com.english.project.dto.PostUpdateRequest;
import com.english.project.mapper.PostMapper;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class PostRepository {

    private final PostMapper postMapper;

    public List<PostDto> findRecentNotices() {
        return postMapper.findRecentNotices();
    }

    public List<PostDto> findBestPosts() {
        return postMapper.findBestPosts();
    }

    public List<PostDto> findPostsByType(String type) {
        return postMapper.findPostsByType(type);
    }

    public PostDto findPostById(Long id) {
        return postMapper.findPostById(id);
    }

    public int increaseViewCount(Long id) {
        return postMapper.increaseViewCount(id);
    }

    public int insertPost(PostDto post) {
        return postMapper.insertPost(post);
    }

    public int updatePost(PostDto post) {
        return postMapper.updatePost(post);
    }

    public int deletePost(Long id) {
        return postMapper.deletePost(id);
    }
}
