package com.example.crud_op.dao;

import java.util.List;

import com.example.crud_op.entity.Student;

public interface studentDao {
	//add student
	public void save(Student theStudent);
	//find by id 
	public Student findById(Integer id);
	//find all student
	public List<Student>findAll();
	//find student by last name
	public List<Student>findByLastName(String theLastName);
	
	public void updateStudentById(Integer id);
	
	
	public void deleteStudentById(Integer id);
}
