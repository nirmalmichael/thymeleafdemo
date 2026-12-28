package com.nirmal.springboot.thymeleaf.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.nirmal.springboot.thymeleaf.service.AppUserService;

@Controller
public class UserAdminController {
	private final AppUserService userService;

	public UserAdminController(AppUserService userService) { this.userService = userService; }

	@GetMapping("/users")
	public String users(Model model) {
		model.addAttribute("users", userService.getUsers());
		return "users";
	}

	@GetMapping("/users/new")
	public String newUser() { return "userForm"; }

	@PostMapping("/users")
	public String createUser(@RequestParam String username, @RequestParam String displayName,
			@RequestParam String password, Model model) {
		String cleanUsername = username.trim();
		String cleanDisplayName = displayName.trim();
		if (!cleanUsername.matches("[A-Za-z0-9._-]{3,50}")) {
			model.addAttribute("error", "Username must be 3-50 characters: letters, numbers, dot, underscore or hyphen.");
			return "userForm";
		}
		if (cleanDisplayName.length() < 2 || cleanDisplayName.length() > 100) {
			model.addAttribute("error", "Full name must be between 2 and 100 characters.");
			return "userForm";
		}
		if (password.length() < 8 || password.length() > 100 || password.isBlank()) {
			model.addAttribute("error", "Password must be 8-100 characters and cannot be blank.");
			return "userForm";
		}
		if (!userService.createUser(cleanUsername, cleanDisplayName, password)) {
			model.addAttribute("error", "That username already exists.");
			return "userForm";
		}
		return "redirect:/users?created";
	}
}
