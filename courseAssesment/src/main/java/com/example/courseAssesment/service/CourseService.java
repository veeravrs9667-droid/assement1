package com.example.courseAssesment.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.courseAssesment.model.Course;

@Service
public class CourseService {

    private final Map<String, Course> courses = new HashMap<>();

    public CourseService() {
        // Hardcoded sample course with 10 lessons for testing
        courses.put("java101", new Course("java101", 10));
    }

    public boolean enroll(String userId, String courseId) {
        Course c = courses.get(courseId);
        return c.enroll(userId);
    }

    public boolean completeLesson(String userId, String courseId, String lessonId) {
        Course c = courses.get(courseId);
        return c.completeLesson(userId, lessonId);
    }

    public Map<String, Object> getProgress(String userId, String courseId) {
        Course c = courses.get(courseId);

        Map<String, Object> progress = new HashMap<>();
        progress.put("totalLessons", c.getTotalLessons());
        progress.put("completed", c.getCompletedCount(userId));

        return progress;
    }
}

