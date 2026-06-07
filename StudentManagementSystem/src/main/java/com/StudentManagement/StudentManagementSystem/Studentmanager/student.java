package com.StudentManagement.StudentManagementSystem.Studentmanager;

public class student {
    // in this we write the logic for jdbc
    private int studentID;
    private String StudentName;
    private String StudentPhone;
    private String StudentCity;

    public student(int studentID, String StudentName,
                   String StudentPhone,
                   String StudentCity) {
        this.studentID = studentID;
        this.StudentName = StudentName;
        this.StudentPhone = StudentPhone;
        this.StudentCity = StudentCity;
    }

    public student(String studentName, String studentPhone, String studentCity) {
        StudentName = studentName;
        StudentPhone = studentPhone;
        StudentCity = studentCity;
    }
    public student()
    {
        super();
    }

    @Override
    public String toString() {
        return "student{" +
                "studentID=" + studentID +
                ", StudentName='" + StudentName + '\'' +
                ", StudentPhone='" + StudentPhone + '\'' +
                ", StudentCity='" + StudentCity + '\'' +
                '}';
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public String getStudentName() {
        return StudentName;
    }

    public void setStudentName(String studentName) {
        StudentName = studentName;
    }

    public String getStudentPhone() {
        return StudentPhone;
    }

    public void setStudentPhone(String studentPhone) {
        StudentPhone = studentPhone;
    }

    public String getStudentCity() {
        return StudentCity;
    }

    public void setStudentCity(String studentCity) {
        StudentCity = studentCity;
    }
}
