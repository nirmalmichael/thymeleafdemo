package com.nirmal.springboot.thymeleaf.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nirmal.springboot.thymeleaf.model.student;

public interface StudentRepository extends JpaRepository<student, Long> {
}
