package com.blog.service;

import java.util.List;

import com.blog.exceptions.ResourceNotFoundException;
import com.blog.modelRequestDto.CommentRequestDto;
import com.blog.modelResponseDto.CommentResponseDto;
import com.blog.payloads.ApiResponse;

public interface CommentService {

	CommentResponseDto createComment(CommentRequestDto commentRequestDto, Integer postId, Integer userId)
			throws ResourceNotFoundException;

	List<CommentResponseDto> findByPost(Integer postId) throws ResourceNotFoundException;

	ApiResponse deleteComment(Integer commentId) throws ResourceNotFoundException;

	List<CommentResponseDto> findByUser(Integer userId) throws ResourceNotFoundException;

}
