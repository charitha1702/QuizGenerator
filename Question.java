
import java.util.ArrayList;

class Question {

    private String question;
    private ArrayList<String> options;
    private String answer;

    public Question(String question, ArrayList<String> options, String answer) {
        this.question = question;
        this.options = options;
        this.answer = answer;
    }

    public String getQuestion() {
        return question;
    }

    public ArrayList<String> getOptions() {
        return options;
    }

    public String getAnswer() {
        return answer;
    }

    public void displayQuestion() {
        System.out.println("\n" + question);

        for (int i = 0; i < options.size(); i++) {
            System.out.println((i + 1) + ". " + options.get(i));
        }
    }

    public boolean checkAnswer(String userAnswer) {
        try {
            int choice = Integer.parseInt(userAnswer.trim());

            if (choice >= 1 && choice <= options.size()) {
                return options.get(choice - 1).equalsIgnoreCase(answer);
            }

            return false;

        } catch (NumberFormatException e) {
            return answer.equalsIgnoreCase(userAnswer.trim());
        }
    }
}
