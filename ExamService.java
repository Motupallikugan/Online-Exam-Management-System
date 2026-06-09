import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class ExamService {

    private ArrayList<Question> questions;

    private ArrayList<Result> results;

    public ExamService() {

        questions = new ArrayList<>();

        results = new ArrayList<>();

        loadQuestions();
    }

    private void loadQuestions() {

        questions.add(
                new Question(
                        "What is Java?",
                        "Programming Language",
                        "Database",
                        "Browser",
                        "Operating System",
                        'A'));

        questions.add(
                new Question(
                        "Which collection stores key-value pairs?",
                        "ArrayList",
                        "HashMap",
                        "Queue",
                        "Stack",
                        'B'));

        questions.add(
                new Question(
                        "Which keyword is used for inheritance?",
                        "implement",
                        "extends",
                        "super",
                        "this",
                        'B'));

        questions.add(
                new Question(
                        "Which DSA follows FIFO?",
                        "Stack",
                        "Array",
                        "Queue",
                        "Tree",
                        'C'));

        questions.add(
                new Question(
                        "Which company developed Java?",
                        "Microsoft",
                        "Google",
                        "Sun Microsystems",
                        "IBM",
                        'C'));
    }

    public int conductExam() {

        Scanner scanner =
                new Scanner(System.in);

        int score = 0;

        System.out.println(
                "\n===== ONLINE EXAM =====");

        for (Question q : questions) {

            q.displayQuestion();

            System.out.print(
                    "Enter Answer (A/B/C/D): ");

            char answer =
                    Character.toUpperCase(
                            scanner.next().charAt(0));

            if (answer ==
                    q.getCorrectAnswer()) {

                score++;
            }
        }

        return score;
    }

    public void saveResult(
            String studentId,
            String studentName,
            int score) {

        results.add(
                new Result(
                        studentId,
                        studentName,
                        score));
    }

    public void showLeaderboard() {

        if (results.isEmpty()) {

            System.out.println(
                    "\nNo Results Available!");

            return;
        }

        Collections.sort(
                results,
                Comparator.comparingInt(
                        Result::getScore)
                        .reversed());

        System.out.println(
                "\n===== LEADERBOARD =====");

        int rank = 1;

        for (Result result : results) {

            System.out.println(

                    rank +
                            ". " +
                            result.getStudentName() +
                            " | Score : " +
                            result.getScore());

            rank++;
        }
    }

    public int getTotalQuestions() {

        return questions.size();
    }

    public void viewQuestions() {

        System.out.println(
                "\n===== QUESTION BANK =====");

        int count = 1;

        for (Question q : questions) {

            System.out.println(
                    "\nQuestion " + count);

            q.displayQuestion();

            count++;
        }
    }
}