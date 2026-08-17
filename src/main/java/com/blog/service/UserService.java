package com.blog.service;

import java.util.List;

import com.blog.exceptions.ResourceNotFoundException;
import com.blog.modelRequestDto.UserRequestDto;
import com.blog.modelRequestDto.UserUpdateRequestDto;
import com.blog.modelResponseDto.UserResponseDto;
import com.blog.payloads.ApiResponse;

public interface UserService {

	UserResponseDto registerUser(UserRequestDto userdto) throws ResourceNotFoundException;

	UserResponseDto updateUser(UserUpdateRequestDto userdto, Integer userId) throws ResourceNotFoundException;

	UserResponseDto getUserById(Integer userId) throws ResourceNotFoundException;

	List<UserResponseDto> getAllUsers();

	ApiResponse deleteUserById(Integer userId) throws ResourceNotFoundException;

	UserResponseDto registerAdmin(UserRequestDto userdto) throws ResourceNotFoundException;

	List<UserResponseDto> searchUserByName(String keyword) throws ResourceNotFoundException;

}
