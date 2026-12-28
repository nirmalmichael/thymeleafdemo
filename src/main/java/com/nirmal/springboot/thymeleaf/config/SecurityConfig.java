package com.nirmal.springboot.thymeleaf.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		return http
				.csrf(csrf -> csrf.ignoringRequestMatchers("/saveStudent", "/api/**"))
				.authorizeHttpRequests(auth -> auth
						.requestMatchers("/users/**").hasRole("ADMIN")
						.anyRequest().permitAll())
				.formLogin(form -> form.defaultSuccessUrl("/users", false).permitAll())
				.logout(logout -> logout.logoutSuccessUrl("/login?logout"))
				.build();
	}

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
