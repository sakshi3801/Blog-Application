package com.blog.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.model.Role;

public interface RoleRepo extends JpaRepository<Role, Integer> {
	
	Optional<Role> findByRoleName(String roleName);
	
}
