package com.unnati.blog.reopositeries;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.unnati.blog.entities.Category;
import com.unnati.blog.entities.Post;
import com.unnati.blog.entities.User;

public interface PostRepo extends JpaRepository<Post, Integer> {
	List<Post>findByUser(User user);
	List<Post> findByCategory(Category category);
	
	//pageable
	Page<Post> findByTitleContaining(String keyword, Pageable pageable);

}
