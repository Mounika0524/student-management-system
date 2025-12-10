package com.codegnan.service;

import com.codegnan.model.Enrollment;

public interface EnrollmentService {
    Enrollment enrollStudent(Long studentId, Long courseId);
}
