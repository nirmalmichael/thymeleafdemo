package com.nirmal.springboot.thymeleaf.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nirmal.springboot.thymeleaf.model.student;
import com.nirmal.springboot.thymeleaf.repository.StudentRepository;

@Service
public class StudentService {

	private final StudentRepository studentRepository;

	public StudentService(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
		if (studentRepository.count() == 0) {
			addStudent("Jhon", "10");
			addStudent("Tom", "20");
		}
	}

	public List<student> getAllStudents() {
		return studentRepository.findAll();
	}

	public student getStudent(Long id) {
		return studentRepository.findById(id).orElse(null);
	}

	public student saveStudent(student student) {
		return studentRepository.save(student);
	}

	public student addStudent(String name, String score) {
		student newStudent = new student();
		newStudent.setName(name);
		newStudent.setScore(score);
		return saveStudent(newStudent);
	}

	public boolean deleteStudent(Long id) {
		if (!studentRepository.existsById(id)) {
			return false;
		}
		studentRepository.deleteById(id);
		return true;
	}
}
