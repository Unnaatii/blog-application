package com.unnati.blog.reopositeries;

import org.springframework.data.jpa.repository.JpaRepository;

import com.unnati.blog.entities.Category;

public interface CategoryRepo extends JpaRepository<Category, Integer>{
	

}
