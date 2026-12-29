package com.nirmal.springboot.thymeleaf.controllers;

import org.springframework.stereotype.Controller;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.ModelAndView;

import com.nirmal.springboot.thymeleaf.model.student;
import com.nirmal.springboot.thymeleaf.service.StudentService;

@Controller
public class HelloController {

	private final StudentService studentService;

	public HelloController(StudentService studentService) {
		this.studentService = studentService;
	}

	@GetMapping("/hello")
	public String hello() {

		return "hello";
	}

	@GetMapping("/sendData")
	public ModelAndView sendData() {
		ModelAndView mav = new ModelAndView("data");
		mav.addObject("message", "Take up one idea");
		return mav;
	}

	@GetMapping("/student")
	public ModelAndView getStudent() {

		ModelAndView mav = new ModelAndView("student");
		student student = new student();
		student.setName("jhon");
		student.setScore("10");
		mav.addObject("student", student);
		return mav;
	}

	@GetMapping("/students")
	public ModelAndView getStudents() {
		ModelAndView mav = new ModelAndView("studentList");
		mav.addObject("students", studentService.getAllStudents());
		return mav;
	}

	@GetMapping("/student/{id}")
	public ModelAndView getStudentById(@PathVariable Long id) {
		student found = studentService.getStudent(id);
		if (found == null) {
			return new ModelAndView("redirect:/students");
		}
		ModelAndView mav = new ModelAndView("student");
		mav.addObject("student", found);
		return mav;
	}

	@GetMapping("/studentForm")
	public ModelAndView displayStudentForm() {

		ModelAndView mav = new ModelAndView("studentForm");
		mav.addObject("student", new student());
		mav.addObject("formTitle", "Add Student");
		return mav;
	}

	@GetMapping("/editStudent/{id}")
	public ModelAndView editStudent(@PathVariable Long id) {
		student found = studentService.getStudent(id);
		if (found == null) {
			return new ModelAndView("redirect:/students");
		}
		ModelAndView mav = new ModelAndView("studentForm");
		mav.addObject("student", found);
		mav.addObject("formTitle", "Update Student");
		return mav;
	}

	@PostMapping("/saveStudent")
	public String saveStudent(@Valid @ModelAttribute("student") student student,
			BindingResult result, Model model) {
		if (result.hasErrors()) {
			model.addAttribute("formTitle", student.getId() == null ? "Add Student" : "Update Student");
			return "studentForm";
		}
		studentService.saveStudent(student);
		return "redirect:/students";
	}

	@PostMapping("/deleteStudent/{id}")
	public String deleteStudent(@PathVariable Long id) {
		studentService.deleteStudent(id);
		return "redirect:/students";
	}
	
}
