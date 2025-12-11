package com.example.courseAssesment.controller;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.courseAssesment.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService service;

    @PostMapping("/{courseId}/enroll")
    public ResponseEntity<String> enroll(
            @PathVariable String courseId,
            @RequestParam String userId
    ) {
        boolean enrolled = service.enroll(userId, courseId);
        
        if (!enrolled)
            return ResponseEntity.status(409).body("User already enrolled");

        return ResponseEntity.ok("Enrolled successfully");
    }

    @PostMapping("/{courseId}/lessons/{lessonId}/complete")
    public ResponseEntity<String> completeLesson(
            @PathVariable String courseId,
            @PathVariable String lessonId,
            @RequestParam String userId
    ) {
        boolean completed = service.completeLesson(userId, courseId, lessonId);

        if (!completed)
            return ResponseEntity.ok("Lesson already completed (idempotent)");

        return ResponseEntity.ok("Lesson marked complete");
    }

    @GetMapping("/progress")
    public ResponseEntity<Map<String, Object>> progress(
            @RequestParam String userId,
            @RequestParam String courseId
    ) {
        return ResponseEntity.ok(service.getProgress(userId, courseId));
    }
}

