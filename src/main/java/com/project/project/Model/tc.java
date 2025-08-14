package com.project.project.Model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class tc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tcNumber;
    private String admissionNumber;
    private String studentName;
    private String fatherName;
    private String motherName;
    private String nationality;
    private String religionCaste;
    private LocalDate dobFigure;
    private String dobWords;
    private String gender;
    private String aadhaarNumber;
    private LocalDate admissionDate;
    private String lastClass;
    private String medium;
    private String lastSchool;
    private String promotionEligible;
    private String reason;
    private String conduct;
    private LocalDate issueDate;
    private String remarks;

@Lob
@Column(name = "student_image", columnDefinition = "LONGBLOB" ,length = 16777215)

private byte[] studentImage;



    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTcNumber() {
        return tcNumber;
    }

    public void setTcNumber(String tcNumber) {
        this.tcNumber = tcNumber;
    }

    public String getAdmissionNumber() {
        return admissionNumber;
    }

    public void setAdmissionNumber(String admissionNumber) {
        this.admissionNumber = admissionNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getMotherName() {
        return motherName;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getReligionCaste() {
        return religionCaste;
    }

    public void setReligionCaste(String religionCaste) {
        this.religionCaste = religionCaste;
    }

    public LocalDate getDobFigure() {
        return dobFigure;
    }

    public void setDobFigure(LocalDate dobFigure) {
        this.dobFigure = dobFigure;
    }

    public String getDobWords() {
        return dobWords;
    }

    public void setDobWords(String dobWords) {
        this.dobWords = dobWords;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAadhaarNumber() {
        return aadhaarNumber;
    }

    public void setAadhaarNumber(String aadhaarNumber) {
        this.aadhaarNumber = aadhaarNumber;
    }

    public LocalDate getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(LocalDate admissionDate) {
        this.admissionDate = admissionDate;
    }

    public String getLastClass() {
        return lastClass;
    }

    public void setLastClass(String lastClass) {
        this.lastClass = lastClass;
    }

    public String getMedium() {
        return medium;
    }

    public void setMedium(String medium) {
        this.medium = medium;
    }

    public String getLastSchool() {
        return lastSchool;
    }

    public void setLastSchool(String lastSchool) {
        this.lastSchool = lastSchool;
    }

    public String getPromotionEligible() {
        return promotionEligible;
    }

    public void setPromotionEligible(String promotionEligible) {
        this.promotionEligible = promotionEligible;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getConduct() {
        return conduct;
    }

    public void setConduct(String conduct) {
        this.conduct = conduct;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public byte[] getStudentImage() {
        return studentImage;
    }

    public void setStudentImage(byte[] studentImage) {
        this.studentImage = studentImage;
    }
}
