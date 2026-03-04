package com.klu;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StudentField {

    @Value("2200")
    private int studentId;

    @Value("Vignesh")
    private String name;

    @Value("AI")
    private String course;

    @Value("4")
    private int year;

    public void display() {
        System.out.println("Field Injection:");
        System.out.println(studentId + " " + name + " " + course + " " + year);
    }
}