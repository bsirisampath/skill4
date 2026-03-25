package com.training.annotation.bean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * PART B – Annotation Configuration
 * Student POJO class using @Component and @Value for injection
 */
@Component("studentAnnotation")
public class Student {

    // ── @Value injects values directly (Setter Injection via annotation) ─
    @Value("2001")
    private int studentId;

    @Value("Arjun Nair")
    private String name;

    @Value("Cloud Computing with AWS")
    private String course;

    @Value("1")
    private int year;

    // ── Default Constructor (required by Spring for @Component) ───────────
    public Student() {}

    // ── Constructor (Constructor Injection) ───────────────────────────────
    public Student(int studentId, String name, String course, int year) {
        this.studentId = studentId;
        this.name      = name;
        this.course    = course;
        this.year      = year;
    }

    // ── Setter Methods ────────────────────────────────────────────────────
    public void setCourse(String course) { this.course = course; }
    public void setYear(int year)        { this.year   = year;   }

    // ── Getters ───────────────────────────────────────────────────────────
    public int    getStudentId() { return studentId; }
    public String getName()      { return name;      }
    public String getCourse()    { return course;    }
    public int    getYear()      { return year;      }

    @Override
    public String toString() {
        return "\n========================================" +
               "\n  Student Details (Annotation Config)"  +
               "\n========================================" +
               "\n  Student ID : " + studentId +
               "\n  Name       : " + name      +
               "\n  Course     : " + course    +
               "\n  Year       : " + year      +
               "\n========================================";
    }
}
