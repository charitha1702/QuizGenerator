
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       JAVA QUIZ GENERATOR");
        System.out.println("================================");

        System.out.print("Enter study material file name: ");
        String filename = sc.nextLine();

        // Create QuizGenerator object
        QuizGenerator generator = new QuizGenerator();

        // Generate questions from file
        ArrayList<Question> allQuestions =
                generator.generateQuestions(filename);

        if (allQuestions.isEmpty()) {
            System.out.println("No questions could be generated!");
            sc.close();
            return;
        }

        System.out.println("\nAvailable Questions: "
                + allQuestions.size());

        System.out.println("\nChoose number of questions:");
        System.out.println("1. 3 Questions");
        System.out.println("2. 5 Questions");
        System.out.println("3. 10 Questions");

        System.out.print("Enter your choice: ");

        int choice;

        try {
            choice = Integer.parseInt(sc.nextLine());

        } catch (NumberFormatException e) {
            System.out.println("Invalid choice!");
            sc.close();
            return;
        }

        int numberOfQuestions;

        switch (choice) {
            case 1:
                numberOfQuestions = 3;
                break;

            case 2:
                numberOfQuestions = 5;
                break;

            case 3:
                numberOfQuestions = 10;
                break;

            default:
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }

        // Check question availability
        if (allQuestions.size() < numberOfQuestions) {
            System.out.println("Only " + allQuestions.size()
                    + " unique questions are available.");
            sc.close();
            return;
        }

        // Select requested number of questions
        ArrayList<Question> selectedQuestions =
                new ArrayList<>(
                    allQuestions.subList(0, numberOfQuestions)
                );

        // Create Quiz object
        Quiz quiz = new Quiz(selectedQuestions);

        // Start quiz
        quiz.startQuiz(sc);

        sc.close();
    }
}
