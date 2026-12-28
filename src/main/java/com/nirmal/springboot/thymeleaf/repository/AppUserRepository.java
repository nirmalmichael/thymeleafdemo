package com.nirmal.springboot.thymeleaf.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nirmal.springboot.thymeleaf.model.AppUser;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
	Optional<AppUser> findByUsernameIgnoreCase(String username);
	boolean existsByUsernameIgnoreCase(String username);
}
