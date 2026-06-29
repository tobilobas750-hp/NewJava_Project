import java.util.Scanner;

public class QuizGame {

    // Questions, options, and answers stored in arrays
    static String[] questions = {
        "What does JVM stand for?",
        "Which keyword declares a variable in Java?",
        "What does CPU stand for?",
        "Which symbol is used for single-line comments in Java?",
        "What is 2 to the power of 8?"
    };

    static String[][] options = {
        {"A. Java Virtual Machine", "B. Java Visual Module", "C. Java Variable Method", "D. Java Verified Machine"},
        {"A. var",                  "B. let",                "C. int",                  "D. define"},
        {"A. Core Processing Unit", "B. Central Process Use","C. Central Processing Unit","D. Computer Personal Unit"},
        {"A. /* */",               "B. //",                 "C. #",                    "D. --"},
        {"A. 128",                 "B. 256",                "C. 512",                  "D. 64"}
    };

    // Correct answer index: 0=A, 1=B, 2=C, 3=D
    static int[] answers = {0, 2, 2, 1, 1};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int score = 0;

        System.out.println("===== JAVA QUIZ GAME =====");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Hello " + name + "! Let's begin.\n");

        // Loop through each question
        for (int i = 0; i < questions.length; i++) {
            System.out.println("Q" + (i + 1) + ": " + questions[i]);
            for (String option : options[i]) System.out.println("  " + option);
            System.out.print("Your answer (A/B/C/D): ");
            String input = scanner.nextLine().toUpperCase().trim();

            // Convert A/B/C/D to index 0/1/2/3
            int chosen = "ABCD".indexOf(input);

            if (chosen == answers[i]) {
                System.out.println("✔ Correct!\n");
                score++;
            } else {
                System.out.println("✘ Wrong! Correct answer: " + options[i][answers[i]] + "\n");
            }
        }

        // Show final result
        System.out.println("===== RESULTS =====");
        System.out.println("Player : " + name);
        System.out.println("Score  : " + score + " / " + questions.length);
        System.out.println("Grade  : " + (score == 5 ? "A+" : score >= 4 ? "A" : score >= 3 ? "B" : score >= 2 ? "C" : "F"));
        scanner.close();
    }
}
