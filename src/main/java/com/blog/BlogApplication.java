package com.blog;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import com.blog.exceptions.ResourceNotFoundException;
import com.blog.model.Role;
import com.blog.model.User;
import com.blog.payloads.AppConstants;
import com.blog.repository.RoleRepo;
import com.blog.repository.UserRepo;

import springfox.documentation.swagger2.annotations.EnableSwagger2;

@SpringBootApplication
@EnableSwagger2
public class BlogApplication implements CommandLineRunner {

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private RoleRepo roleRepo;

	@Autowired
	private UserRepo userRepo;

	public static void main(String[] args) {
		SpringApplication.run(BlogApplication.class, args);
	}

	// Model Mapper Bean
	@Bean
	public ModelMapper modelMapper() {
		return new ModelMapper();
	}

	// Message Properties Bean
	@Bean
	public LocalValidatorFactoryBean validator(MessageSource ms) {

		LocalValidatorFactoryBean lvfb = new LocalValidatorFactoryBean();
		lvfb.setValidationMessageSource(ms);

		return lvfb;

	}

	@Override
	public void run(String... args) throws Exception {

		try {

			Role admin = new Role();
			admin.setRoleId(AppConstants.ROLE_ADMIN);
			admin.setRoleName("ROLE_ADMIN");

			Role user = new Role();
			user.setRoleId(AppConstants.ROLE_USER);
			user.setRoleName("ROLE_USER");

			List<Role> roles = List.of(admin, user);

			roleRepo.saveAll(roles);

		} catch (Exception e) {
			e.printStackTrace();
		}

		// Default Initial Admin Setup

		Role userRole = this.roleRepo.findById(AppConstants.ROLE_USER)
				.orElseThrow(() -> new ResourceNotFoundException("Role", "Role Id", AppConstants.ROLE_USER));

		Role adminRole = this.roleRepo.findById(AppConstants.ROLE_ADMIN)
				.orElseThrow(() -> new ResourceNotFoundException("Role", "Role Id", AppConstants.ROLE_ADMIN));

		boolean existsByEmail = userRepo.existsByEmail("admin@example.com");

		if (existsByEmail) {

		} else {
			User admin = new User();

			admin.setEmail("admin@example.com");
			admin.setAbout("Default Admin");
			admin.setName("Default Admin");
			admin.getRoles().add(adminRole);
			admin.getRoles().add(userRole);
			admin.setPassword(passwordEncoder.encode("Admin@123"));

			userRepo.save(admin);

		}

	}

}
