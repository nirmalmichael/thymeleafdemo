package com.nirmal.springboot.thymeleaf.service;

import java.util.Collection;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.nirmal.springboot.thymeleaf.model.AppUser;
import com.nirmal.springboot.thymeleaf.repository.AppUserRepository;

@Service
public class AppUserService implements UserDetailsService {
	private final AppUserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public AppUserService(AppUserRepository userRepository, PasswordEncoder passwordEncoder,
			@Value("${app.admin.username:admin}") String adminUsername,
			@Value("${app.admin.password:ChangeMe123!}") String adminPassword) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;

		String normalizedAdminUsername = adminUsername.trim();
		if (!userRepository.existsByUsernameIgnoreCase(normalizedAdminUsername)) {
			userRepository.save(new AppUser(normalizedAdminUsername, "System Administrator",
					passwordEncoder.encode(adminPassword), "ROLE_ADMIN"));
		}
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		AppUser account = userRepository.findByUsernameIgnoreCase(username.trim())
				.orElseThrow(() -> new UsernameNotFoundException("User not found"));
		return User.withUsername(account.getUsername())
				.password(account.getPassword())
				.authorities(account.getRole())
				.build();
	}

	public synchronized boolean createUser(String username, String displayName, String password) {
		String normalizedUsername = username.trim();
		if (userRepository.existsByUsernameIgnoreCase(normalizedUsername)) {
			return false;
		}
		userRepository.save(new AppUser(normalizedUsername, displayName.trim(),
				passwordEncoder.encode(password), "ROLE_USER"));
		return true;
	}

	public Collection<AppUser> getUsers() {
		return userRepository.findAll().stream()
				.sorted((first, second) -> first.getUsername().toLowerCase(Locale.ROOT)
						.compareTo(second.getUsername().toLowerCase(Locale.ROOT)))
				.toList();
	}
}
