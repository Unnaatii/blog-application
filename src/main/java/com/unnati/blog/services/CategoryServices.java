package com.unnati.blog.services;

import java.util.List;

import com.unnati.blog.payloads.CategoryDto;

public interface CategoryServices {

	
	CategoryDto createCategory(CategoryDto categoryDto);
	CategoryDto updateCategory(CategoryDto categoryDto,Integer categoryId);
	CategoryDto getCategory(Integer categoryId);
	List<CategoryDto> getCategories();
	void deleteCategory(Integer categoryId);
	
	
	
}
