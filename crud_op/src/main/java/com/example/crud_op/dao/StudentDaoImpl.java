package com.example.crud_op.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.crud_op.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@Repository
public class StudentDaoImpl implements studentDao{
	private EntityManager theEntityManager;
	
	@Autowired
	public StudentDaoImpl(EntityManager theEntity) {
		this.theEntityManager= theEntityManager;
	}

	@Override
	public void save(Student theStudent) {
		theEntityManager.persist(theStudent);
		
	}

	@Override
	public Student findById(Integer id) {
		Student s=theEntityManager.find(Student.class,id);
		return s;
	}

	@Override
	public List<Student> findAll() {
		TypedQuery<Student>query=theEntityManager.createQuery("from sudent",Student.class);
		List<Student>students=query.getResultList();
		return students;
	}

	@Override
	public List<Student> findByLastName(String theLastName) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateStudentById(Integer id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteStudentById(Integer id) {
		// TODO Auto-generated method stub
		
	}
	
}
