package com.bookapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookapp.Repo.StudentRepository;
import com.bookapp.model.Student;
import com.bookapp.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	@Autowired
	private StudentService service;
	
	@PostMapping
	public Student addStudent(@RequestBody Student student) {
		return service.saveStudent(student);
	}
	
	@GetMapping
	public List<Student> getStudents(){
		return service.getAllStudent();
	}
	
	@PutMapping
	public Student updateStudent(@RequestBody Student student) {
		return service.updateStudent(student);
	}
	
	@DeleteMapping("/{id}") 
	public String delsteStudent(@PathVariable Long id) {
		service.deleteStudent(id);
		return "Student deleted";
	}

}
