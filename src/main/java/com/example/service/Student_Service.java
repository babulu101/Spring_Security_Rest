package com.example.service;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.entity.Student;
import com.example.repo.Student_Repo;

@Service
public class Student_Service implements UserDetailsService{
	@Autowired
	private Student_Repo repo;
	@Autowired
	private PasswordEncoder encod;
	public void save_Student(Student student) {
		student.setPassword(encod.encode(student.getPassword()));
		repo.save(student);
	}
	public List<Student> get() {
		return repo.findAll();
	}
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		Student user=repo.findByUsername(username);
		
		return new User(user.getUsername(), user.getPassword(),Collections.emptyList());
	}
}
