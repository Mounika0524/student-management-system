package com.codegnan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codegnan.model.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
}
