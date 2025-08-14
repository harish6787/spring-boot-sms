package com.project.project.Model;

import jakarta.persistence.*;

@Entity
public class mark {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentName;
    private String studentClass;

    private int tamil, english, math, science, social, total;
    private String grade;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentClass() { return studentClass; }
    public void setStudentClass(String studentClass) { this.studentClass = studentClass; }

    public int getTamil() { return tamil; }
    public void setTamil(int tamil) { this.tamil = tamil; }

    public int getEnglish() { return english; }
    public void setEnglish(int english) { this.english = english; }

    public int getMath() { return math; }
    public void setMath(int math) { this.math = math; }

    public int getScience() { return science; }
    public void setScience(int science) { this.science = science; }

    public int getSocial() { return social; }
    public void setSocial(int social) { this.social = social; }

    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
}
