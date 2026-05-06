package com.quizmaster;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Scanner;

public class QuizService1 {

    static Scanner sc = new Scanner(System.in);

    // USER STORY 7.1 + 7.2
    // Shuffle Questions + Display Quiz Summary
    public static void startEnhancedQuiz(String username) {

        ArrayList<Integer> studentAnswers = new ArrayList<>();

        int score = 0;
        int totalQuestions = 10;

        try {

            Connection con = DBConnection.getConnection();

            // STEP 1: Get Student ID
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

            // STEP 2: USER STORY 7.1 Shuffle Questions
            String quizQuery = "SELECT * FROM question ORDER BY RAND() LIMIT 10";

            PreparedStatement quizPs = con.prepareStatement(quizQuery);

            ResultSet rs = quizPs.executeQuery();

            int questionNumber = 1;

            // STEP 3: Display Random Questions
            while (rs.next()) {

                System.out.println("=================================");
                System.out.println("Question " + questionNumber);
                System.out.println(rs.getString("question_text"));

                System.out.println("1. " + rs.getString("option1"));
                System.out.println("2. " + rs.getString("option2"));
                System.out.println("3. " + rs.getString("option3"));
                System.out.println("4. " + rs.getString("option4"));

                System.out.println("Enter Your Answer (1-4):");

                int userAnswer = sc.nextInt();

                // Invalid Input Validation
                while (userAnswer < 1 || userAnswer > 4) {

                    System.out.println("Invalid Option! Please enter between 1 to 4:");
                    userAnswer = sc.nextInt();
                }

                // Store Answers in Collection
                studentAnswers.add(userAnswer);

                // Check Correct Answer
                int correctAnswer = rs.getInt("correct_option");

                if (userAnswer == correctAnswer) {

                    score++;
                }

                questionNumber++;
            }

            // STEP 4: Calculate Wrong Answers
            int wrongAnswers = totalQuestions - score;

            // STEP 5: Grade + Performance Message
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

            // STEP 6: Store Score in DB
            String scoreQuery = "INSERT INTO score(student_id,total_score,grade) VALUES(?,?,?)";

            PreparedStatement scorePs = con.prepareStatement(scoreQuery);

            scorePs.setInt(1, studentId);
            scorePs.setInt(2, score);
            scorePs.setString(3, grade);

            scorePs.executeUpdate();

            // STEP 7: USER STORY 7.2 Display Quiz Summary
            System.out.println("=================================");
            System.out.println("===== QUIZ SUMMARY =====");
            System.out.println("Total Questions : " + totalQuestions);
            System.out.println("Correct Answers : " + score);
            System.out.println("Wrong Answers   : " + wrongAnswers);
            System.out.println("Final Score     : " + score + "/" + totalQuestions);
            System.out.println("Grade           : " + grade);
            System.out.println("Performance     : " + message);
            System.out.println("=================================");

        } catch (Exception e) {

            System.out.println("Quiz Enhancement Error: " + e);
        }
    }
}