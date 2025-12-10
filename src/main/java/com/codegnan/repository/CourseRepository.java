package com.codegnan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codegnan.model.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
	
}
