package com.example.demo;

public class Student {

    private String name;
    private int age;
    private String grade;
    private String studentId;
    private String email;

    public Student() {
    }

    public Student(String name, int age, String grade, String studentId, String email) {
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.studentId = studentId;
        this.email = email;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGrade() { return grade; }
    public String getStudentId() { return studentId; }
    public String getEmail() { return email; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setGrade(String grade) { this.grade = grade; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public void setEmail(String email) { this.email = email; }
}