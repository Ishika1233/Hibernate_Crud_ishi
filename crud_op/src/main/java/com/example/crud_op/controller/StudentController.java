package com.example.crud_op.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.crud_op.dao.studentDao;
import com.example.crud_op.entity.Student;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/api")
public class StudentController {
	private studentDao theStudentDao;
	public StudentController(studentDao theStudentDao) {
		this.theStudentDao=theStudentDao;
	}
	
	@GetMapping("/student/{id}")
	public Student getStudentById(@PathVariable Integer id) {
		Student s=theStudentDao.findById(id);
		return s;
	}
	
	@GetMapping("/students")
	public List<Student>getAll(){
		return theStudentDao.findAll();
	}
	
	@GetMapping("/students/lastName/{lastname}")
	public List<Student>getStudentByLastName(@PathVariable String lastname){
		return theStudentDao.findByLastName(lastname);
	}
	
	@PostMapping("/students")
	public String addStudent(@RequestBody Student s) {
		theStudentDao.save(s);
		return"student added successfully";
	}
	
	@PutMapping("/students{id}")
	public String updateStudentById(@PathVariable Integer id) {
		theStudentDao.updateStudentById(id);
		return "student updated successfully";
	}
	
	@DeleteMapping("/students/{id}")
	public String deleteStudentById(@PathVariable Integer id) {
		theStudentDao.deleteStudentById(id);
		return "deleted successfully";
	}
}
