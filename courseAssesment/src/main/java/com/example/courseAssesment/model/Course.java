package com.example.courseAssesment.model;

import java.util.*;

public class Course {

    private final String id;
    private final int totalLessons;
    private final Set<String> enrolledUsers = new HashSet<>();
    private final Map<String, Set<String>> userCompletedLessons = new HashMap<>();

    public Course(String id, int totalLessons) {
        this.id = id;
        this.totalLessons = totalLessons;
    }

    public boolean enroll(String userId) {
        return enrolledUsers.add(userId); // returns false if already enrolled
    }

    public boolean completeLesson(String userId, String lessonId) {
        userCompletedLessons.putIfAbsent(userId, new HashSet<>());
        return userCompletedLessons.get(userId).add(lessonId); 
    }

    public int getCompletedCount(String userId) {
        return userCompletedLessons.getOrDefault(userId, Collections.emptySet()).size();
    }

    public int getTotalLessons() {
        return totalLessons;
    }
}
