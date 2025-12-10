package com.codegnan.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codegnan.exception.ResourceNotFoundException;
import com.codegnan.model.Student;
import com.codegnan.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {
	
	private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

	@Override
	public Student create(Student student) {
		return repository.save(student);
	}

	@Override
	public Student update(Long id, Student student) {
		Student exist = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
        exist.setFullName(student.getFullName());
        exist.setEmail(student.getEmail());
        exist.setMobile(student.getMobile());
        exist.setAddress(student.getAddress());
        return repository.save(exist);
	}

	@Override
	public Student getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
	}

	@Override
	public List<Student> getAll() {
		return repository.findAll();
	}

	@Override
	public void delete(Long id) {
		Student exist = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
		repository.delete(exist);
	}

}
