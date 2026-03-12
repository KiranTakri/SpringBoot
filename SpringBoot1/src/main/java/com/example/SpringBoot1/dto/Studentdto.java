package com.example.SpringBoot1.dto;

import lombok.Data;

@Data
public class Studentdto {
    private Long id;
    private String name;
    private String email;

    public Studentdto(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
}
