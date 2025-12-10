package com.codegnan.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.codegnan.exception.ResourceNotFoundException;
import com.codegnan.model.Course;
import com.codegnan.model.Enrollment;
import com.codegnan.model.Student;
import com.codegnan.repository.CourseRepository;
import com.codegnan.repository.EnrollmentRepository;
import com.codegnan.repository.StudentRepository;
import com.codegnan.service.EnrollmentService;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;
    private final EnrollmentRepository enrollmentRepo;

    public EnrollmentServiceImpl(StudentRepository studentRepo,
                                 CourseRepository courseRepo,
                                 EnrollmentRepository enrollmentRepo) {
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
        this.enrollmentRepo = enrollmentRepo;
    }

    @Override
    public Enrollment enrollStudent(Long studentId, Long courseId) {

        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + studentId));

        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + courseId));

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrolledOn(LocalDate.now());

        return enrollmentRepo.save(enrollment);
    }
}
