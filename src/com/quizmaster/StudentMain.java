package com.quizmaster;

import java.sql.SQLException;
import java.util.Scanner;

public class StudentMain {

    public static void main(String[] args) throws SQLException {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("===== QUIZ MASTER APPLICATION =====");
            System.out.println("1. Student Registration");
            System.out.println("2. Student Login & Start Quiz");
            System.out.println("3. View My Score");
            System.out.println("4. View Top Scorer");
            System.out.println("5. Admin Panel");
            System.out.println("6. Exit");
            System.out.println("Enter Your Choice:");

            int choice;

            try {

                choice = sc.nextInt();
                sc.nextLine();

            } catch (Exception e) {

                System.out.println("Invalid Input! Please enter numbers only.");
                sc.nextLine();

                // USER STORY 8.1
                if (!continueOption(sc)) {
                    System.out.println("Thank You");
                    System.exit(0);
                }

                continue;
            }

            switch (choice) {

                // STUDENT REGISTRATION
                case 1:
                    StudentService.registerStudent();
                    break;

                // STUDENT LOGIN + START QUIZ
                case 2:

                    System.out.println("Enter Username:");
                    String username = sc.nextLine();

                    System.out.println("Enter Password:");
                    String password = sc.nextLine();

                    boolean status = StudentService.loginStudent(username, password);

                    if (status) {

                        System.out.println("Welcome To Java Quiz");
                        System.out.println("Questions will be shuffled randomly...");

                        QuizService1.startEnhancedQuiz(username);

                    } else {

                        System.out.println("Invalid Login");
                    }

                    break;

                // VIEW MY SCORE
                case 3:
                    QuizService.viewMyScore();
                    break;

                // VIEW TOP SCORER
                case 4:
                    QuizService.viewTopScorer();
                    break;

                // ADMIN PANEL
                case 5:

                    while (true) {

                        System.out.println("===== ADMIN PANEL =====");
                        System.out.println("1. Add New Question");
                        System.out.println("2. View All Student Scores");
                        System.out.println("3. Search Student Score By ID");
                        System.out.println("4. View Top Scorer");
                        System.out.println("5. Prevent Duplicate Question");
                        System.out.println("6. Edit Existing Question");
                        System.out.println("7. Delete Question");
                        System.out.println("8. Shuffle Preview Questions");
                        System.out.println("9. Back To Main Menu");
                        System.out.println("Enter Your Choice:");

                        int adminChoice;

                        try {

                            adminChoice = sc.nextInt();
                            sc.nextLine();

                        } catch (Exception e) {

                            System.out.println("Invalid Input! Please enter numbers only.");
                            sc.nextLine();

                            if (!continueOption(sc)) {
                                System.out.println("Thank You");
                                System.exit(0);
                            }

                            continue;
                        }

                        switch (adminChoice) {

                            case 1:
                                AdminService.addNewQuestion();
                                break;

                            case 2:
                                AdminService.viewAllStudentScores();
                                break;

                            case 3:
                                AdminService.searchStudentScoreById();
                                break;

                            case 4:
                                QuizService.viewTopScorer();
                                break;

                            case 5:
                                AdminService.addQuestionWithDuplicateCheck();
                                break;

                            case 6:
                                AdminService.editQuestion();
                                break;

                            case 7:
                                AdminService.deleteQuestion();
                                break;

                            case 8:
                                System.out.println("Shuffle feature is active during quiz start.");
                                break;

                            case 9:
                                System.out.println("Returning To Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid Choice");
                        }

                        // USER STORY 8.1
                        if (adminChoice == 9 || !continueOption(sc)) {
                            break;
                        }
                    }

                    break;

                // EXIT
                case 6:
                    System.out.println("Thank You");
                    System.exit(0);
                    break;

                // INVALID CHOICE
                default:
                    System.out.println("Invalid Choice");
            }

            // USER STORY 8.1
            if (!continueOption(sc)) {
                System.out.println("Thank You");
                System.exit(0);
            }
        }
    }

    // USER STORY 8.1
    // Continue / Exit Option
    public static boolean continueOption(Scanner sc) {

        System.out.println("Do you want to continue? (Y/N)");

        String choice = sc.nextLine();

        return choice.equalsIgnoreCase("Y");
    }
}