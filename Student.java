package com.example.demo;

public class Student {

    private int id;
    private String name;
    private String course;
    private char section;
    private double grade;

    public Student() {
    }

    public Student(int id, String name, String course, char section, double grade) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.section = section;
        this.grade = grade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public char getSection() {
        return section;
    }

    public void setSection(char section) {
        this.section = section;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }
}
