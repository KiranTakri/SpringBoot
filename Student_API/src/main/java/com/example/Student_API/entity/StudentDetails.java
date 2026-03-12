package com.example.Student_API.entity;

public class StudentDetails {
    private Long id;
    private String name;
    private String email;
    private String regNo;

    public StudentDetails(Long id, String name, String email, String regNo) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.regNo = regNo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRegNo() {
        return regNo;
    }

    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }
}
