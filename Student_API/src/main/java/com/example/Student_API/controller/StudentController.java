package com.example.Student_API.controller;

import com.example.Student_API.entity.StudentDetails;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentController {
    private Map<Long, StudentDetails> student=new HashMap<>();
    @GetMapping
    public ResponseEntity<List<StudentDetails>> getAllStudentDetails(){
        return ResponseEntity.ok(new ArrayList<>(student.values()));
    }
    @PostMapping
    public ResponseEntity<StudentDetails> createStudentDetails(@RequestBody StudentDetails details){
        student.put(details.getId(),details);
        return ResponseEntity.status(HttpStatus.CREATED).body(details);
    }
    @GetMapping("/{id}")
    public ResponseEntity<StudentDetails> getStudentById(@PathVariable Long id){
        StudentDetails std=student.get(id);
        if(std==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(std);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<StudentDetails> deleteStudent(@PathVariable Long id){
        StudentDetails std=student.remove(id);
        if(std==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(std);
    }

}
