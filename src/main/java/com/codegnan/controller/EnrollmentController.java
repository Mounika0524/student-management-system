package com.codegnan.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.codegnan.model.Enrollment;
import com.codegnan.service.EnrollmentService;

@RestController
@RequestMapping("/enrollments")
@CrossOrigin(origins = "*")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @PostMapping("/{studentId}/course/{courseId}")
    public ResponseEntity<Enrollment> enroll(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {

        return ResponseEntity.ok(service.enrollStudent(studentId, courseId));
    }
}
