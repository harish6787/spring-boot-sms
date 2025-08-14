package com.project.project.Model;

import java.time.LocalDate;

import jakarta.persistence.*;


@Entity
public class Fees {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    
     private String studentName;
    private String rollNumber;
    private Double feesAmount;
    private LocalDate paymentDate;

     public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public Double getFeesAmount() {
        return feesAmount;
    }

    public void setFeesAmount(Double feesAmount) {
        this.feesAmount = feesAmount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }
}
