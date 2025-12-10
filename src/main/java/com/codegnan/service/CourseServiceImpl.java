package com.codegnan.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codegnan.exception.ResourceNotFoundException;
import com.codegnan.model.Course;
import com.codegnan.repository.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService {
	
	private final CourseRepository repository;
	
	public CourseServiceImpl(CourseRepository repository) {
        this.repository = repository;
    }

	@Override
	public Course create(Course course) {
		return repository.save(course);
	}

	@Override
	public Course update(Long id, Course course) {

		Course existing = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + id));

		existing.setCourseName(course.getCourseName());
		existing.setDescription(course.getDescription());
		existing.setFee(course.getFee());

		return repository.save(existing);
	}

	@Override
	public Course getById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + id));
	}

	@Override
	public List<Course> getAll() {
		return repository.findAll();
	}

	@Override
	public void delete(Long id) {
		Course existing = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + id));

		repository.delete(existing);
	}
}