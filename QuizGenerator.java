
import java.io.*;
import java.util.*;

class QuizGenerator {

    public ArrayList<Question> generateQuestions(String filename) {

        ArrayList<Question> questions = new ArrayList<>();
        StringBuilder content = new StringBuilder();

        // Common words that should not become answers
        HashSet<String> stopWords = new HashSet<>(Arrays.asList(
            "the", "is", "are", "was", "were", "a", "an",
            "and", "or", "but", "to", "of", "in", "on",
            "for", "with", "by", "from", "as", "it",
            "this", "that", "these", "those", "be", "can",
            "has", "have", "had", "which", "what", "when",
            "where", "who", "how", "their", "they", "its"
        ));

        try {

            // Step 1: Read the text file
            BufferedReader br = new BufferedReader(
                    new FileReader(filename));

            String line;

            while ((line = br.readLine()) != null) {
                content.append(line).append(" ");
            }

            br.close();

            // Step 2: Split content into sentences
            String[] sentences = content.toString().split("(?<=[.!?])\\s+");

            // Step 3: Extract meaningful words
            LinkedHashSet<String> vocabulary = new LinkedHashSet<>();

            for (String sentence : sentences) {

                String[] words = sentence.split("\\s+");

                for (String word : words) {

                    String cleanWord = word.replaceAll(
                            "[^a-zA-Z0-9]", "");

                    if (cleanWord.length() >= 4 &&
                        !stopWords.contains(cleanWord.toLowerCase())) {

                        vocabulary.add(cleanWord);
                    }
                }
            }

            // Check whether enough words exist for MCQs
            if (vocabulary.size() < 4) {
                System.out.println(
                    "Not enough meaningful words in the file!");
                return questions;
            }

            // Step 4: Generate questions
            Random random = new Random();

            for (String sentence : sentences) {

                String[] words = sentence.split("\\s+");

                for (String word : words) {

                    String answer = word.replaceAll(
                            "[^a-zA-Z0-9]", "");

                    if (answer.length() < 4 ||
                        stopWords.contains(answer.toLowerCase())) {
                        continue;
                    }

                    // Create a blank in the sentence
                    String pattern = "(?i)\\b" +
                            java.util.regex.Pattern.quote(answer) +
                            "\\b";

                    String blankSentence = sentence.replaceFirst(
                            pattern, "________");

                    // Skip if replacement did not happen
                    if (blankSentence.equals(sentence)) {
                        continue;
                    }

                    // Step 5: Generate four options
                    ArrayList<String> options = new ArrayList<>();

                    options.add(answer);

                    ArrayList<String> distractors =
                            new ArrayList<>(vocabulary);

                    distractors.removeIf(w ->
                            w.equalsIgnoreCase(answer));

                    Collections.shuffle(distractors);

                    for (int i = 0; i < 3 && i < distractors.size(); i++) {
                        options.add(distractors.get(i));
                    }

                    if (options.size() == 4) {

                        Collections.shuffle(options);

                        // Step 6: Create Question object
                        Question q = new FillBlankQuestion(
                                "Complete the sentence: " + blankSentence,
                                options,
                                answer
                        );

                        questions.add(q);
                    }
                }
            }

            // Step 7: Shuffle questions
            Collections.shuffle(questions);

        } catch (FileNotFoundException e) {

            System.out.println("Study material file not found!");

        } catch (IOException e) {

            System.out.println("Error reading study material!");
        }

        return questions;
    }
}
