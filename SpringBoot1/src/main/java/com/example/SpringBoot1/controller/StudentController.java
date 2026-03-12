package com.example.SpringBoot1.controller;

import com.example.SpringBoot1.dto.Studentdto;
import com.example.SpringBoot1.entity.Student;
import com.example.SpringBoot1.repo.StudentRepo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    private final StudentRepo studentRepo;

    public StudentController(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    @GetMapping("/student")
    public List<Student> getDetails(){
        return studentRepo.findAll();
    }
}
