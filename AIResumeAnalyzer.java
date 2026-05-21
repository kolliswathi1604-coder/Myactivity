
        
import java.util.Scanner;

public class AIResumeAnalyzer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] requiredSkills = {
                "java",
                "sql",
                "html",
                "css",
                "javascript",
                "github",
                "spring",
                "mysql"
        };

        System.out.println("===== AI RESUME ANALYZER =====");
        System.out.println("Paste Your Resume Content:");

        String resume = sc.nextLine().toLowerCase();

        System.out.println("\n===== ANALYSIS RESULT =====");
        int score = 0;

        for (String skill : requiredSkills) {

            if (resume.contains(skill)) {
                System.out.println(skill + " : FOUND");
                score += 10;
            } else {
                System.out.println(skill + " : MISSING");
            }
        }

        System.out.println("\nResume Score: " + score + "%");

        if (score >= 70) {
            System.out.println("Excellent Resume!");
        } else if (score >= 50) {
            System.out.println("Good Resume, but needs improvement.");
        } else {
            System.out.println("Resume needs more technical skills.");
        }

        System.out.println("\n===== SUGGESTIONS =====");

        if (!resume.contains("github")) {
            System.out.println("- Add GitHub projects");
        }

        if (!resume.contains("sql")) {
            System.out.println("- Learn SQL basics");
        }

        if (!resume.contains("spring")) {
         System.out.println("- Learn Spring Framework");
        }

        if (!resume.contains("javascript")) {
            System.out.println("- Add JavaScript skills");
        }

        System.out.println("\nAnalysis Completed Successfully!");
    }
}
