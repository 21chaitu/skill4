package com.klu;


public class StudentSetter {

    private int studentId;
    private String name;
    private String course;
    private int year;

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void display() {
        System.out.println("Setter Injection:");
        System.out.println(studentId + " " + name + " " + course + " " + year);
    }
}