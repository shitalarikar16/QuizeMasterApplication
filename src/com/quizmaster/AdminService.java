package com.quizmaster;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class AdminService {

    static Scanner sc = new Scanner(System.in);


    // USER STORY 3.1 : ADD NEW QUESTION

    public static void addNewQuestion() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("Enter Question Text:");
            String questionText = sc.nextLine();

            System.out.println("Enter Option 1:");
            String option1 = sc.nextLine();

            System.out.println("Enter Option 2:");
            String option2 = sc.nextLine();

            System.out.println("Enter Option 3:");
            String option3 = sc.nextLine();

            System.out.println("Enter Option 4:");
            String option4 = sc.nextLine();

            System.out.println("Enter Correct Option (1-4):");
            int correctOption = sc.nextInt();
            sc.nextLine();

            while (correctOption < 1 || correctOption > 4) {
                System.out.println("Invalid Option! Enter between 1-4:");
                correctOption = sc.nextInt();
                sc.nextLine();
            }

            String query = "INSERT INTO question(question_text,option1,option2,option3,option4,correct_option) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, questionText);
            ps.setString(2, option1);
            ps.setString(3, option2);
            ps.setString(4, option3);
            ps.setString(5, option4);
            ps.setInt(6, correctOption);

            int i = ps.executeUpdate();

            if (i > 0) {
                System.out.println("Question Added Successfully");
            } else {
                System.out.println("Failed To Add Question");
            }

        } catch (Exception e) {
            System.out.println("Add Question Error: " + e);
        }
    }

  
    // USER STORY 3.2 : VIEW ALL STUDENT SCORES

    public static void viewAllStudentScores() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT st.id, st.first_name, st.username, sc.total_score, sc.grade " +
                    "FROM student st JOIN score sc ON st.id = sc.student_id " +
                    "ORDER BY sc.total_score ASC";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("===== ALL STUDENT SCORES =====");

            while (rs.next()) {

                System.out.println("Student ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("first_name"));
                System.out.println("Username: " + rs.getString("username"));
                System.out.println("Score: " + rs.getInt("total_score"));
                System.out.println("Grade: " + rs.getString("grade"));
                System.out.println("---------------------------");
            }

        } catch (Exception e) {
            System.out.println("View Score Error: " + e);
        }
    }


    // USER STORY 3.3 : SEARCH STUDENT SCORE BY ID
   
    public static void searchStudentScoreById() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("Enter Student ID:");
            int studentId = sc.nextInt();
            sc.nextLine();

            String query = "SELECT st.id, st.first_name, st.last_name, st.username, sc.total_score, sc.grade " +
                    "FROM student st JOIN score sc ON st.id = sc.student_id " +
                    "WHERE st.id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("===== STUDENT SCORE DETAILS =====");
                System.out.println("Student ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("first_name") + " " + rs.getString("last_name"));
                System.out.println("Username: " + rs.getString("username"));
                System.out.println("Score: " + rs.getInt("total_score"));
                System.out.println("Grade: " + rs.getString("grade"));

            } else {

                System.out.println("Student ID Not Found");
            }

        } catch (Exception e) {
            System.out.println("Search Error: " + e);
        }
    }

   
    // USER STORY 6.1 : PREVENT DUPLICATE QUESTIONS
    
    public static void addQuestionWithDuplicateCheck() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("Enter Question Text:");
            String questionText = sc.nextLine();

            // Duplicate Check
            String checkQuery = "SELECT * FROM question WHERE question_text=?";
            PreparedStatement checkPs = con.prepareStatement(checkQuery);
            checkPs.setString(1, questionText);

            ResultSet checkRs = checkPs.executeQuery();

            if (checkRs.next()) {
                System.out.println("Question already exists. Duplicate not allowed.");
                return;
            }

            System.out.println("Enter Option 1:");
            String option1 = sc.nextLine();

            System.out.println("Enter Option 2:");
            String option2 = sc.nextLine();

            System.out.println("Enter Option 3:");
            String option3 = sc.nextLine();

            System.out.println("Enter Option 4:");
            String option4 = sc.nextLine();

            System.out.println("Enter Correct Option (1-4):");
            int correctOption = sc.nextInt();
            sc.nextLine();

            while (correctOption < 1 || correctOption > 4) {
                System.out.println("Invalid Option! Enter between 1-4:");
                correctOption = sc.nextInt();
                sc.nextLine();
            }

            String insertQuery = "INSERT INTO question(question_text,option1,option2,option3,option4,correct_option) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(insertQuery);

            ps.setString(1, questionText);
            ps.setString(2, option1);
            ps.setString(3, option2);
            ps.setString(4, option3);
            ps.setString(5, option4);
            ps.setInt(6, correctOption);

            int i = ps.executeUpdate();

            if (i > 0) {
                System.out.println("Question Added Successfully");
            }

        } catch (Exception e) {
            System.out.println("Duplicate Check Error: " + e);
        }
    }

    // USER STORY 6.2 : EDIT EXISTING QUESTION

    public static void editQuestion() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("Enter Question ID To Edit:");
            int questionId = sc.nextInt();
            sc.nextLine();

            String checkQuery = "SELECT * FROM question WHERE id=?";
            PreparedStatement Ps = con.prepareStatement(checkQuery);
            Ps.setInt(1, questionId);

            ResultSet rs = Ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Question ID Not Found");
                return;
            }

            System.out.println("Enter New Question Text:");
            String questionText = sc.nextLine();

            System.out.println("Enter New Option 1:");
            String option1 = sc.nextLine();

            System.out.println("Enter New Option 2:");
            String option2 = sc.nextLine();

            System.out.println("Enter New Option 3:");
            String option3 = sc.nextLine();

            System.out.println("Enter New Option 4:");
            String option4 = sc.nextLine();

            System.out.println("Enter New Correct Option (1-4):");
            int correctOption = sc.nextInt();
            sc.nextLine();

            String updateQuery = "UPDATE question SET question_text=?, option1=?, option2=?, option3=?, option4=?, correct_option=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(updateQuery);

            ps.setString(1, questionText);
            ps.setString(2, option1);
            ps.setString(3, option2);
            ps.setString(4, option3);
            ps.setString(5, option4);
            ps.setInt(6, correctOption);
            ps.setInt(7, questionId);

            int i = ps.executeUpdate();

            if (i > 0) {
                System.out.println("Question Updated Successfully");
            }

        } catch (Exception e) {
            System.out.println("Edit Question Error: " + e);
        }
    }

    // USER STORY 6.3 : DELETE QUESTION
  
    public static void deleteQuestion() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("Enter Question ID To Delete:");
            int questionId = sc.nextInt();
            sc.nextLine();

            String deleteQuery = "DELETE FROM question WHERE id=?";

            PreparedStatement ps = con.prepareStatement(deleteQuery);

            ps.setInt(1, questionId);

            int i = ps.executeUpdate();

            if (i > 0) {
                System.out.println("Question Deleted Successfully");
            } else {
                System.out.println("Question ID Not Found");
            }

        } catch (Exception e) {
            System.out.println("Delete Question Error: " + e);
        }
    }
}