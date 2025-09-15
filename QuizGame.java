// Importing Scanner class for user input
import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the keyboard
        Scanner sc = new Scanner(System.in);

        // Total number of quiz questions
        int totalQuestions = 5;
        // Variable to count correct answers
        int correctAnswers = 0;

        // Display welcome message and instructions
        System.out.println("Welcome to the Quiz Game!");
        System.out.println("Please answer by typing A, B, C, or D.\n");

        // ================= Question 1 =================
        System.out.println("Q1: What is the capital of France?");
        System.out.println("A. Paris");
        System.out.println("B. Rome");
        System.out.println("C. Madrid");
        System.out.println("D. Berlin");

        // Call method to validate user input (ensures only A-D is accepted)
        String answer1 = getValidAnswer(sc);
        // Check if answer is correct
        if (answer1.equals("A")) {
            correctAnswers++;
        }

        // ================= Question 2 =================
        System.out.println("\nQ2: Which data type is used to store whole numbers in Java?");
        System.out.println("A. float");
        System.out.println("B. int");
        System.out.println("C. double");
        System.out.println("D. char");

        String answer2 = getValidAnswer(sc);
        // Using switch-case to check correctness
        switch (answer2) {
            case "B":
                correctAnswers++;
                break;
        }

        // ================= Question 3 =================
        System.out.println("\nQ3: Who developed the Java programming language?");
        System.out.println("A. James Gosling");
        System.out.println("B. Dennis Ritchie");
        System.out.println("C. Bjarne Stroustrup");
        System.out.println("D. Guido van Rossum");

        String answer3 = getValidAnswer(sc);
        if (answer3.equals("A")) {
            correctAnswers++;
        }

        // ================= Question 4 =================
        System.out.println("\nQ4: Which keyword is used to create a subclass in Java?");
        System.out.println("A. super");
        System.out.println("B. class");
        System.out.println("C. extends");
        System.out.println("D. implements");

        String answer4 = getValidAnswer(sc);
        switch (answer4) {
            case "C":
                correctAnswers++;
                break;
        }

        // ================= Question 5 =================
        System.out.println("\nQ5: Which operator is used to compare two values in Java?");
        System.out.println("A. ==");
        System.out.println("B. =");
        System.out.println("C. !=");
        System.out.println("D. <=");

        String answer5 = getValidAnswer(sc);
        if (answer5.equals("A")) {
            correctAnswers++;
        }

        // ================= Final Score =================
        // Calculate score as a percentage
        double scorePercentage = ((double) correctAnswers / totalQuestions) * 100;

        // Display the results
        System.out.println("\nQuiz Finished!");
        System.out.println("Correct Answers: " + correctAnswers + "/" + totalQuestions);
        System.out.println("Your Score: " + scorePercentage + "%");

        // Close the Scanner to prevent resource leak
        sc.close();
    }

    // Method to validate user input (keeps asking until input is A, B, C, or D)
    private static String getValidAnswer(Scanner sc) {
        String answer;
        while (true) { // infinite loop until valid input is given
            System.out.print("Your answer: ");
            // Convert input to uppercase to make comparison easier
            answer = sc.nextLine().toUpperCase();
            // Check if input is A, B, C, or D using regex
            if (answer.matches("[ABCD]")) {
                break; // exit loop if valid
            } else {
                // If invalid, show error and ask again
                System.out.println("Invalid input! Please enter only A, B, C, or D.");
            }
        }
        return answer; // return the validated answer
    }
}
