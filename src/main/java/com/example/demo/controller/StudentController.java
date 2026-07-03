package com.example.demo.controller;

import com.example.demo.entity.Students;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    private List<Students> students = new ArrayList<>(List.of(new Students(1, "Zay", 50), new Students(2, "Joka", 50)));

    @GetMapping("/students")
    public List<Students> getStudents() {
        return students;
    }

    @GetMapping("/token")
    public CsrfToken getToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/students")
    public void setStudents(@RequestBody Students student) {
        students.add(student);
    }
}
