package com.quizmaster;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Scanner;

public class QuizService {

    static Scanner sc = new Scanner(System.in);

    // User Story 2.1 + 2.2 + 5.1
    public static void startQuiz(String username) {

        ArrayList<Integer> studentAnswers = new ArrayList<>();

        int score = 0;

        try {

            Connection con = DBConnection.getConnection();

            // Get Student ID
            String studentQuery = "SELECT id FROM student WHERE username=?";
            PreparedStatement studentPs = con.prepareStatement(studentQuery);
            studentPs.setString(1, username);

            ResultSet studentRs = studentPs.executeQuery();

            int studentId = 0;

            if (studentRs.next()) {
                studentId = studentRs.getInt("id");

            } else {
                System.out.println("Student not found");
                return;
            }

            // Fetch Quiz Questions
            String quizQuery = "SELECT * FROM question LIMIT 10";
            PreparedStatement quizPs = con.prepareStatement(quizQuery);

            ResultSet rs = quizPs.executeQuery();

            int questionNumber = 1;

            while (rs.next()) {

                System.out.println("Question " + questionNumber);
                System.out.println(rs.getString("question_text"));

                System.out.println("1. " + rs.getString("option1"));
                System.out.println("2. " + rs.getString("option2"));
                System.out.println("3. " + rs.getString("option3"));
                System.out.println("4. " + rs.getString("option4"));

                System.out.println("Enter Your Answer (1-4):");

                int userAnswer = sc.nextInt();

                while (userAnswer < 1 || userAnswer > 4) {
                    System.out.println("Invalid Option! Enter between 1 to 4:");
                    userAnswer = sc.nextInt();
                }

                studentAnswers.add(userAnswer);

                int correctAnswer = rs.getInt("correct_option");

                if (userAnswer == correctAnswer) {
                    score++;
                }

                questionNumber++;
            }

            // Grade + Message
            String grade;
            String message;

            if (score >= 8) {

                grade = "A";
                message = "Excellent";

            } else if (score >= 5) {

                grade = "B";
                message = "Good";

            } else {

                grade = "C";
                message = "Needs Improvement";
            }

            // Store Score
            String scoreQuery = "INSERT INTO score(student_id,total_score,grade) VALUES(?,?,?)";

            PreparedStatement scorePs = con.prepareStatement(scoreQuery);

            scorePs.setInt(1, studentId);
            scorePs.setInt(2, score);
            scorePs.setString(3, grade);

            int i = scorePs.executeUpdate();

            if (i > 0) {

                System.out.println("===== QUIZ RESULT =====");
                System.out.println("Final Score: " + score + "/10");
                System.out.println("Grade: " + grade);
                System.out.println("Performance: " + message);

            } else {

                System.out.println("Score Not Saved");
            }

        } catch (Exception e) {

            System.out.println("Quiz Error: " + e);
        }
    }

    // User Story 2.3 View My Score
    public static void viewMyScore() {

        try {

            sc.nextLine();

            System.out.println("Enter Username:");
            String username = sc.nextLine();

            System.out.println("Enter Password:");
            String password = sc.nextLine();

            Connection con = DBConnection.getConnection();

            String query = "SELECT s.total_score, s.grade " +
                           "FROM student st JOIN score s ON st.id = s.student_id " +
                           "WHERE st.username=? AND st.password=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int score = rs.getInt("total_score");
                String grade = rs.getString("grade");

                String message;

                if (score >= 8) {
                    message = "Excellent";

                } else if (score >= 5) {
                    message = "Good";

                } else {
                    message = "Needs Improvement";
                }

                System.out.println("===== MY SCORE =====");
                System.out.println("Score: " + score);
                System.out.println("Grade: " + grade);
                System.out.println("Performance: " + message);

            } else {

                System.out.println("Invalid Username/Password or No Score Found");
            }

        } catch (Exception e) {

            System.out.println("View Score Error: " + e);
        }
    }

    // User Story 5.2 Top Scorer
    public static void viewTopScorer() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT st.first_name, st.last_name, sc.total_score " +
                           "FROM student st JOIN score sc ON st.id = sc.student_id " +
                           "WHERE sc.total_score = (SELECT MAX(total_score) FROM score)";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("===== TOP SCORER =====");

            while (rs.next()) {

                System.out.println("Student Name: " +
                        rs.getString("first_name") + " " +
                        rs.getString("last_name"));

                System.out.println("Top Score: " +
                        rs.getInt("total_score"));

                System.out.println("----------------------");
            }

        } catch (Exception e) {

            System.out.println("Top Scorer Error: " + e);
        }
    }
}