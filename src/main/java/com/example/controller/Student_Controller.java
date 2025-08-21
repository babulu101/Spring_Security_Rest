package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Student;
import com.example.service.Student_Service;

@RestController
public class Student_Controller {
	
	@Autowired
	private Student_Service service;

	@PostMapping("/save")
	public String save(@RequestBody Student studnet) {
		service.save_Student(studnet);
		return "Student data saved successfully";
	}
	
	@GetMapping("getAll")
	public List<Student> getAll() {
		return service.get();
	}
	
	
	
}
