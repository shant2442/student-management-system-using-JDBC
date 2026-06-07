package com.StudentManagement.StudentManagementSystem.demo;

import com.StudentManagement.StudentManagementSystem.Studentmanager.student;
import com.StudentManagement.StudentManagementSystem.Studentmanager.studentDao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class start {

    public static void main(String[] args) throws SQLException {

        System.out.println("welcome to the student Management System app");
        Scanner sc = new Scanner(System.in);
        int input;
        while(true)
        {
            System.out.println("press 1 to add student");
            System.out.println("press 2 to delete student");
            System.out.println("press 3 to display student");
            System.out.println("press 4 to exit ");
            input = sc.nextInt();
            sc.nextLine();

            if(input==1)
            {
               // add student

                System.out.println("Enter user name");
                String name=sc.nextLine();
                System.out.println("Enter user phone number ");
                String phone=sc.nextLine();
                System.out.println("Enter use city");
                String city=sc.nextLine();
                student st=new student(name,phone,city);
              boolean f=  studentDao.InsertStudentToDB(st);
              if(f)
              {
                  System.out.println("Student added successfully");
              }
              else
              {
                  System.out.println("Student not added successfully");
                  System.out.println("please try again");
              }
                System.out.println(st);
            } else if (input==2) {

                //delete student
                System.out.println("Enter Student ID to Delete");
                int ID=sc.nextInt();
               boolean f= studentDao.deleteStudent(ID);
//                boolean f=studentDao.deleteStudent();
                if(f)
                {
                    System.out.println("Student deleted successfully");
                }
                else{
                    System.out.println("Student not deleted successfully , something went wrong please try again ..");
                }

            }
            else if(input==3)
            {
                //display student
             studentDao.showallStudents();

            }
            else if(input==4)
            {
                //exit

                break;
            }else {

            }

        }
        System.out.println("thank you for using my application ....");
        System.out.println("see you soon bye bye ");




    }
}
