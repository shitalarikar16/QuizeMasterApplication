package com.quizmaster;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentService {
	static Scanner sc = new Scanner(System.in);
	//Student Registration
	
	public static  void registerStudent() throws SQLException
	{
		 //Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Name:");
        String firstName = sc.nextLine();

        System.out.println("Enter Last Name:");
        String lastName = sc.nextLine();

        System.out.println("Enter Username:");
        String username = sc.nextLine();

        System.out.println("Enter Password:");
        String password = sc.nextLine();

        System.out.println("Enter City:");
        String city = sc.nextLine();

        System.out.println("Enter Email:");
        String email = sc.nextLine();

        System.out.println("Enter Mobile:");
        String mobile = sc.nextLine();
     // Empty validation
        if (Validation.isEmpty(firstName) || Validation.isEmpty(lastName) ||
            Validation.isEmpty(username) || Validation.isEmpty(password) ||
            Validation.isEmpty(city) || Validation.isEmpty(email) ||
            Validation.isEmpty(mobile)) {

            System.out.println("No field should be empty");
            return;
        }

        // Email validation
        if (!Validation.isValidEmail(email)) {
            System.out.println("Invalid Email Format");
            return;
        }

        // Mobile validation
        if (!Validation.isValidMobile(mobile)) {
            System.out.println("Mobile must be exactly 10 digits");
            return;
        }

        // Password validation
        if (!Validation.isValidPassword(password)) {
            System.out.println("Password must be minimum 6 characters");
            return;
        }

        Connection con=null;
		try {
			con = DBConnection.getConnection();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}

        // Duplicate Username Check
        String checkQuery = "SELECT * FROM student WHERE username=?";
        PreparedStatement Ps = con.prepareStatement(checkQuery);
        Ps.setString(1, username);

        ResultSet rs = Ps.executeQuery();

        if (rs.next()) {
            System.out.println("Username already exists");
            return;
        }

        // Insert Student
        String insertQuery = "INSERT INTO student(first_name,last_name,username,password,city,email,mobile) VALUES(?,?,?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(insertQuery);

        ps.setString(1, firstName);
        ps.setString(2, lastName);
        ps.setString(3, username);
        ps.setString(4, password);
        ps.setString(5, city);
        ps.setString(6, email);
        ps.setString(7, mobile);

        int i = ps.executeUpdate();

        if (i > 0) {
            System.out.println("Registration Successful");
        } else {
            System.out.println("Registration Failed");
        }

    } 
	
	 // User Story 1.2 Student Login
	public static boolean loginStudent(String username, String password) {

        try {

            Connection con = DBConnection.getConnection();

            String loginQuery = "SELECT * FROM student WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(loginQuery);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Login Successful");
                return true;

            } else {

                System.out.println("Invalid Username or Password");
            }

        } catch (Exception e) {

            System.out.println("Login Error: " + e);
        }

        return false;
    }
}

