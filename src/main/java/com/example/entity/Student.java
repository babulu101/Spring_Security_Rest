package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="student")
@Data
public class Student {

	@Id
	private String username;
	private String name;
	private int id;
	private String password;
	
	
	
}
