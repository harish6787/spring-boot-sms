package com.project.project.Model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;

@Entity
public class Admission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   private String fullName;
    private LocalDate dateOfBirth;
    private String gender;
    private String bloodGroup;
    private String aadhaarNumber;

    private String mobileNumber;
    private String alternateNumber;
    private String email;
    private String address;
    private String city;
    private String state;
    private String pincode;

    private String fatherName;
    private String motherName;
    private String fatherOccupation;
    private String motherOccupation;
    private String parentContact;
    private String parentEmail;

    private String admissionClass;
    private String previousSchool;
    private String board;
    private String percentage;
    private String tcNumber;

    private String emergencyName;
    private String emergencyRelation;
    private String emergencyContact;

    private String medicalCondition;
    private String transportMode;
    private String pickupPoint;

   @Lob
    @Column(name = "student_image", columnDefinition = "LONGBLOB")
    private byte[] studentImage;


    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id=id;
    }

    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }
    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getAadhaarNumber() {
        return aadhaarNumber;
    }
    public void setAadhaarNumber(String aadhaarNumber) {
        this.aadhaarNumber = aadhaarNumber;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }
    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getAlternateNumber() {
        return alternateNumber;
    }
    public void setAlternateNumber(String alternateNumber) {
        this.alternateNumber = alternateNumber;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }
    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }
    public void setPincode(String pincode) {
        this.pincode = pincode;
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

    public String getFatherOccupation() {
        return fatherOccupation;
    }
    public void setFatherOccupation(String fatherOccupation) {
        this.fatherOccupation = fatherOccupation;
    }

    public String getMotherOccupation() {
        return motherOccupation;
    }
    public void setMotherOccupation(String motherOccupation) {
        this.motherOccupation = motherOccupation;
    }

    public String getParentContact() {
        return parentContact;
    }
    public void setParentContact(String parentContact) {
        this.parentContact = parentContact;
    }

    public String getParentEmail() {
        return parentEmail;
    }
    public void setParentEmail(String parentEmail) {
        this.parentEmail = parentEmail;
    }

    public String getAdmissionClass() {
        return admissionClass;
    }
    public void setAdmissionClass(String admissionClass) {
        this.admissionClass = admissionClass;
    }

    public String getPreviousSchool() {
        return previousSchool;
    }
    public void setPreviousSchool(String previousSchool) {
        this.previousSchool = previousSchool;
    }

    public String getBoard() {
        return board;
    }
    public void setBoard(String board) {
        this.board = board;
    }

    public String getPercentage() {
        return percentage;
    }
    public void setPercentage(String percentage) {
        this.percentage = percentage;
    }

    public String getTcNumber() {
        return tcNumber;
    }
    public void setTcNumber(String tcNumber) {
        this.tcNumber = tcNumber;
    }

    public String getEmergencyName() {
        return emergencyName;
    }
    public void setEmergencyName(String emergencyName) {
        this.emergencyName = emergencyName;
    }

    public String getEmergencyRelation() {
        return emergencyRelation;
    }
    public void setEmergencyRelation(String emergencyRelation) {
        this.emergencyRelation = emergencyRelation;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }
    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }

    public String getMedicalCondition() {
        return medicalCondition;
    }
    public void setMedicalCondition(String medicalCondition) {
        this.medicalCondition = medicalCondition;
    }

    public String getTransportMode() {
        return transportMode;
    }
    public void setTransportMode(String transportMode) {
        this.transportMode = transportMode;
    }

    public String getPickupPoint() {
        return pickupPoint;
    }
    public void setPickupPoint(String pickupPoint) {
        this.pickupPoint = pickupPoint;
    }

    
    public byte[] getStudentImage() {
         return studentImage; 
        }
    public void setStudentImage(byte[] studentImage) {
         this.studentImage = studentImage; 
        }

}
