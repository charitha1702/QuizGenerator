
import java.util.ArrayList;

class FillBlankQuestion extends Question {

    public FillBlankQuestion(String question,
                             ArrayList<String> options,
                             String answer) {

        super(question, options, answer);
    }

    @Override
    public void displayQuestion() {

        System.out.println("\n[FILL IN THE BLANK]");
        super.displayQuestion();
    }
}
