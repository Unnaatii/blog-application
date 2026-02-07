package com.unnati.blog.services;

import java.util.List;

import org.springframework.data.domain.Page;

import com.unnati.blog.entities.Post;
import com.unnati.blog.payloads.PostDto;
import com.unnati.blog.payloads.PostResponse;

public interface PostService {

	//create
	PostDto createPost(PostDto postDto,Integer userId,Integer catId);
	PostDto updatePost(PostDto postDto,Integer postId);
	void deletePost(Integer postId);
	List<PostDto> getAllPost();
	PostDto getPostById(Integer postId);
	
	//get all post by category
	List<PostDto> getPostByCategory(Integer categoryId);
	
	//get all by user
	List<PostDto> getPostByUser(Integer userId);
	
	//search post
	//List<Post>searchPosts(String keyword);
	
	PostResponse getAllPosts(int pageNumber, int pageSize, String sortBy, String direction);

    PostResponse searchPosts(String keyword, int pageNumber, int pageSize, String sortBy, String direction);

	
}
