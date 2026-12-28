package com.nirmal.springboot.thymeleaf.controllers;

import com.nirmal.springboot.thymeleaf.model.student;
import com.nirmal.springboot.thymeleaf.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentApiController {

    private final StudentService studentService;

    public StudentApiController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<?> saveStudent(@Valid @RequestBody student student, BindingResult result) {
        if (result.hasErrors()) {
            var errors = new java.util.LinkedHashMap<String, String>();
            result.getFieldErrors().forEach(error -> errors.putIfAbsent(error.getField(), error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(java.util.Map.of("errors", errors));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.saveStudent(student));
    }

    @PutMapping
    public ResponseEntity<?> updateStudent(@Valid @RequestBody student student, BindingResult result) {
        if (result.hasErrors()) {
            var errors = new java.util.LinkedHashMap<String, String>();
            result.getFieldErrors().forEach(error -> errors.putIfAbsent(error.getField(), error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(java.util.Map.of("errors", errors));
        }

        if (student.getId() == null) {
            return ResponseEntity.badRequest().body(java.util.Map.of("error", "id is required"));
        }

        var existingStudent = studentService.getStudent(student.getId());
        if (existingStudent == null) {
            return ResponseEntity.notFound().build();
        }

        existingStudent.setName(student.getName());
        existingStudent.setScore(student.getScore());
        return ResponseEntity.ok(studentService.saveStudent(existingStudent));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (!studentService.deleteStudent(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
