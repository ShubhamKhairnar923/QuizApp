import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class QuizApp {
    
     static class Question {

        String questionText;
        String[] options;
        char correctOption;

          Question(String questionText, String[] options, char correctOption) {
            this.questionText = questionText;
            this.options = options;
            this.correctOption = Character.toUpperCase(correctOption);
        }
     }

       public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int score = 0;
        String varOcg = ""; // example variable to follow instructions

         List<Question> questions = Arrays.asList(
            new Question("Which language runs in a web browser?",
                         new String[]{"A) Java", "B) C", "C) Python", "D) JavaScript"}, 'D'),
            new Question("What does HTML stand for?",
                         new String[]{"A) Hyper Trainer Marking Language", "B) Hyper Text Markup Language",
                                      "C) Hyper Text Marketing Language", "D) Hyper Text Markup Leveler"}, 'B'),
            new Question("Which company developed Java?",
                         new String[]{"A) Sun Microsystems", "B) Microsoft", "C) Google", "D) IBM"}, 'A')
        );

        System.out.println("=== Welcome to the Online Quiz ===\n");

        // Loop through each question
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println((i + 1) + ". " + q.questionText);
            for (String option : q.options) {
                System.out.println(option);
            }
            System.out.print("Your answer (A/B/C/D): ");
            char answer = Character.toUpperCase(sc.next().charAt(0));

            if (answer == q.correctOption) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer is: " + q.correctOption + "\n");
            }
        }

        // Show final score
        System.out.println("=== Quiz Finished ===");
        System.out.println("Your Score: " + score + " / " + questions.size());

        sc.close();
    
       }
}
