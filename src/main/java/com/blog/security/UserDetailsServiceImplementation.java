package com.blog.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.blog.model.User;
import com.blog.repository.UserRepo;

@Service
public class UserDetailsServiceImplementation implements UserDetailsService {

	@Autowired
	private UserRepo userRepo;
	
	//Loading User From Database
	//Before this, Extend User by UserDetails	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		User user = userRepo.findByEmail(username)
				.orElseThrow(() -> new UsernameNotFoundException("User Not Found with Username : " + username));

		return user;

	}

}
