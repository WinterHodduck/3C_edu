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

    public int insertPost(PostDto post); // 글 저장. 저장 후 post.id에 새 글 번호가 채워짐
    
    public int updatePost(PostDto post); // 제목, 내용 수정

    public int deletePost(Long id); // 글 삭제
}
