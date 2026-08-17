package com.blog.modelResponseDto;

import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {

	private String userId;

	private String name;

	private String email;

	private String about;

	private Set<RoleResponseDto> roles;

}
