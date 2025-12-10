package com.codegnan.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codegnan.model.Course;

@Service
public interface CourseService {
	Course create(Course course);

	Course update(Long id, Course course);

	Course getById(Long id);

	List<Course> getAll();

	void delete(Long id);
}
