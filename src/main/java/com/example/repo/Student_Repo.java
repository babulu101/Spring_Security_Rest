package com.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.Student;

public interface Student_Repo extends JpaRepository<Student, String>{
	public Student findByUsername(String username);

}
