import java.util.Scanner;

public class AIInterviewPreparationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
                "What is OOP?",
                "What is JDBC?",
                "What is GitHub?",
                "What is Exception Handling?",
                "What is SQL?"
        };

        String[] answers = {
                "object oriented programming",
                "java database connectivity",
                "code hosting platform",
                "handling runtime errors",
                "structured query language"
        };

        int score = 0;

        System.out.println("===== AI INTERVIEW PREPARATION SYSTEM =====");

        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        System.out.println("\nWelcome " + name + "!");
        System.out.println("Interview Started...\n");

        for (int i = 0; i < questions.length; i++) {

            System.out.println("Question " + (i + 1) + ": " + questions[i]);
            System.out.print("Your Answer: ");

            String userAnswer = sc.nextLine().toLowerCase();

            if (userAnswer.contains(answers[i])) {
                System.out.println("Correct Answer!\n");
                score += 20;
            } else {
                System.out.println("Incorrect or Partial Answer.\n");
            }
        }

        System.out.println("===== INTERVIEW RESULT =====");
        System.out.println("Candidate Name: " + name);
        System.out.println("Final Score: " + score + "%");

        if (score >= 80) {
            System.out.println("Excellent Performance!");
        } else if (score >= 50) {
            System.out.println("Good Performance, Improve Technical Skills.");
        } else {
            System.out.println("Need More Practice.");
        }

        System.out.println("\n===== AI SUGGESTIONS =====");

        if (score < 80) {
            System.out.println("- Practice Java Interview Questions");
            System.out.println("- Improve SQL Knowledge");
            System.out.println("- Learn Git and GitHub");
            System.out.println("- Improve Communication Skills");
        }

        System.out.println("\nInterview Analysis Completed Successfully!");
    }
}