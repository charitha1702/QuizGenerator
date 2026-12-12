
import java.util.ArrayList;
import java.util.Scanner;

class Quiz {

    private ArrayList<Question> questions;

    public Quiz(ArrayList<Question> questions) {
        this.questions = questions;
    }

    public void startQuiz(Scanner sc) {

        int score = 0;

        System.out.println("\n===== QUIZ STARTED =====");

        for (int i = 0; i < questions.size(); i++) {

            System.out.println("\nQuestion " + (i + 1)
                    + " of " + questions.size());

            Question q = questions.get(i);

            q.displayQuestion();

            System.out.print("Enter your answer (1-4): ");
            String userAnswer = sc.nextLine();

            if (q.checkAnswer(userAnswer)) {
                System.out.println("Correct Answer!");
                score++;
            } else {
                System.out.println("Wrong Answer!");
                System.out.println("Correct Answer: " + q.getAnswer());
            }
        }

        displayResult(score);
    }

    public void displayResult(int score) {

        int total = questions.size();

        double percentage = (score * 100.0) / total;

        System.out.println("\n===== QUIZ RESULT =====");
        System.out.println("Total Questions: " + total);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " + (total - score));
        System.out.printf("Percentage: %.2f%%\n", percentage);

        if (percentage >= 80) {
            System.out.println("Excellent Performance!");
        } else if (percentage >= 50) {
            System.out.println("Good Attempt!");
        } else {
            System.out.println("Keep Practicing!");
        }
    }
}
