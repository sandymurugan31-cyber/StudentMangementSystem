package com.student.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.student.model.Student;
import com.student.util.DBConnection;

public class StudentDAO {

    public void addStudent(Student student) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                "INSERT INTO students(name, department, marks) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, student.getName());
            ps.setString(2, student.getDepartment());
            ps.setInt(3, student.getMarks());
            ps.executeUpdate();

            System.out.println("Student Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}