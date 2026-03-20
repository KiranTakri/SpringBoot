package com.example.Mapping_Practice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "jpa_laptop")
public class Laptop {
    @Id
    private int lapId;
    private String modelName;
    private String brand;
    @OneToOne
    @JoinColumn(name = "student_id")
    private Student student;
}
