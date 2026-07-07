package com.student.main;

import java.util.Scanner;

import com.student.dao.StudentDAO;
import com.student.model.Student;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        Student student = new Student(name, dept, marks);

        StudentDAO dao = new StudentDAO();

        dao.addStudent(student);

        sc.close();
    }
}