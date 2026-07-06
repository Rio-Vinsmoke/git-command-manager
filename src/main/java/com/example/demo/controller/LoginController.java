package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

@RestController
public class LoginController {

    // Home API
    @GetMapping("/")
    public String home() {
        return "Welcome to Student Login API";
    }

    // Login API
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> user) {

        Map<String, String> response = new HashMap<>();

        String username = user.get("username");
        String password = user.get("password");

        if ("student".equals(username) && "student123".equals(password)) {
            response.put("message", "Login Successful");
        } else {
            response.put("message", "Invalid Username or Password");
        }

        return response;
    }

    // Student Details API
    @GetMapping("/student")
    public Map<String, Object> getStudent() {

        Map<String, Object> student = new HashMap<>();

        student.put("id", 23);
        student.put("name", "Mohit Venkata Sai");
        student.put("course", "B.Tech CSE");
        student.put("university", "VIT-AP");

        return student;
    }

    // Course Details API
    @GetMapping("/course")
    public Map<String, Object> getCourse() {

        Map<String, Object> course = new HashMap<>();

        course.put("courseId", "CSE101");
        course.put("courseName", "Computer Science");
        course.put("credits", 4);

        return course;
    }

    // Student List API
    @GetMapping("/students")
    public List<Map<String, Object>> getStudents() {

        List<Map<String, Object>> students = new ArrayList<>();

        Map<String, Object> s1 = new HashMap<>();
        s1.put("id", 1);
        s1.put("name", "Mohit");
        s1.put("course", "CSE");

        Map<String, Object> s2 = new HashMap<>();
        s2.put("id", 2);
        s2.put("name", "Rahul");
        s2.put("course", "ECE");

        students.add(s1);
        students.add(s2);

        return students;
    }
}