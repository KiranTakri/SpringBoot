package com.example.SpringBoot1.service.Imp;

import com.example.SpringBoot1.dto.Studentdto;
import com.example.SpringBoot1.entity.Student;
import com.example.SpringBoot1.repo.StudentRepo;
import com.example.SpringBoot1.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentImplentation implements StudentService {
    private final StudentRepo studentRepo;

    public StudentImplentation(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }


    @Override
    public List<Studentdto> getAllStudent() {
        List<Student> students=StudentRepo.findAll();
        return List.of();
    }
}
