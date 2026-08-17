package com.blog.security;

import com.blog.modelResponseDto.UserResponseDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JwtAuthResponse {

	// Token will be send through cookie
	// If you dont want it from JSON Body, Delete this field
	private String Token;

	private UserResponseDto userResponseDto;

}
