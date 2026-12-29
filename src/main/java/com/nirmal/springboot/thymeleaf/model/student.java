package com.nirmal.springboot.thymeleaf.model;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import org.springframework.beans.factory.annotation.Value;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@NotBlank(message = "Name is required.")
	@Size(min = 2, max = 60, message = "Name must be between 2 and 60 characters.")
	@Pattern(regexp = "^\\p{L}+(?: +\\p{L}+)*$", message = "Use letters only !!! nirmal, with single spaces between words.")
	private String name;
	@NotBlank(message = "Score is required.")
	@Pattern(regexp = "^(100|[1-9]?[0-9])$", message = "Score must be a whole number from 0 to 100.")
	private String score;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getScore() {
		return score;
	}

	public void setScore(String score) {
		this.score = score;
	}
	

}
