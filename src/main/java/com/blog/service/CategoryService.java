package com.blog.service;

import java.util.List;

import com.blog.exceptions.ResourceNotFoundException;
import com.blog.modelRequestDto.CategoryRequestDto;
import com.blog.modelResponseDto.CategoryResponseDto;
import com.blog.payloads.ApiResponse;

public interface CategoryService {

	CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto);

	CategoryResponseDto updateCategory(CategoryRequestDto categoryRequestDto, Integer categoryId)
			throws ResourceNotFoundException;

	ApiResponse deleteCategory(Integer categoryId);

	CategoryResponseDto getCategory(Integer categoryId) throws ResourceNotFoundException;

	List<CategoryResponseDto> getAllCategories();

}
