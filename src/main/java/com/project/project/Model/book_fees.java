package com.project.project.Model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class book_fees {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private int studentId;
    private String studentName;
    private String className;

    private BigDecimal bookFee;
    private BigDecimal labFee;
    private BigDecimal sportsFee;
    private BigDecimal otherFee;

    private BigDecimal total;
  private BigDecimal paid = BigDecimal.ZERO;


   public Long getId() {
    return id;
}
    public void setId(Long id){
        this.id=id;
    }

       public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public BigDecimal getBookFee() {
        return bookFee;
    }

    public void setBookFee(BigDecimal bookFee) {
        this.bookFee = bookFee;
    }

    public BigDecimal getLabFee() {
        return labFee;
    }

    public void setLabFee(BigDecimal labFee) {
        this.labFee = labFee;
    }

    public BigDecimal getSportsFee() {
        return sportsFee;
    }

    public void setSportsFee(BigDecimal sportsFee) {
        this.sportsFee = sportsFee;
    }

    public BigDecimal getOtherFee() {
        return otherFee;
    }

    public void setOtherFee(BigDecimal otherFee) {
        this.otherFee = otherFee;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

   
    public BigDecimal getPaid() { // ✅ Changed to BigDecimal
        return paid;
    }

    public void setPaid(BigDecimal paid) { // ✅ Changed to BigDecimal
        this.paid = paid;
    }
 }

