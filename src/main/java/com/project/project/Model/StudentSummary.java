package com.project.project.Model;

public class StudentSummary {
    private String studentName;
    private String rollNumber;
    private double percentage;

    public StudentSummary(String studentName, String rollNumber, double percentage) {
        this.studentName = studentName;
        this.rollNumber = rollNumber;
        this.percentage = percentage;
    }

    public String getStudentName() { return studentName; }
    public String getRollNumber() { return rollNumber; }
    public double getPercentage() { return percentage; }
}
