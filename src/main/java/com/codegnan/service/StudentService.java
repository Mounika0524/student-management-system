package com.codegnan.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codegnan.model.Student;

@Service
public interface StudentService {
	Student create(Student student);

	Student update(Long id, Student student);

	Student getById(Long id);

	List<Student> getAll();

	void delete(Long id);
}
