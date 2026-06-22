package com.productotec.example.productotec;

import com.productotec.example.productotec.model.Role;
import com.productotec.example.productotec.model.User;
import com.productotec.example.productotec.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class ProductotecApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductotecApplication.class, args);
	}
		@Bean
		CommandLineRunner init(UserRepository repo, PasswordEncoder encoder) {
			return args -> {
				if (repo.findByUsername("admin").isEmpty()) {
					User user = new User();
					user.setUsername("admin");
					user.setPassword(encoder.encode("1234"));
					user.setRole(Role.ROLE_ADMIN);
					repo.save(user);
				}
			};
		}
	}

