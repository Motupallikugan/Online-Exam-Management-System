import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner =
                new Scanner(System.in);

        ExamService examService =
                new ExamService();

        while (true) {

            System.out.println(
                    "\n===== ONLINE EXAM MANAGEMENT SYSTEM =====");

            System.out.println(
                    "1. Start Exam");

            System.out.println(
                    "2. View Leaderboard");

            System.out.println(
                    "3. Search Student");

            System.out.println(
                    "4. Exit");

            System.out.print(
                    "\nEnter Choice: ");

            int choice =
                    scanner.nextInt();

            switch (choice) {

                case 1:

                    scanner.nextLine();

                    System.out.print(
                            "\nEnter Student ID: ");

                    String studentId =
                            scanner.nextLine();

                    System.out.print(
                            "Enter Student Name: ");

                    String studentName =
                            scanner.nextLine();

                    Student student =
                            new Student(
                                    studentId,
                                    studentName);

                    int score =
                            examService.conductExam();

                    student.setScore(score);

                    DataStore.students.put(
                            studentId,
                            student);

                    examService.saveResult(
                            studentId,
                            studentName,
                            score);

                    System.out.println(
                            "\n===== EXAM RESULT =====");

                    student.displayStudent();

                    System.out.println(
                            "\nTotal Questions : "
                                    + examService.getTotalQuestions());

                    System.out.println(
                            "Correct Answers : "
                                    + score);

                    double percentage =
                            ((double) score /
                                    examService.getTotalQuestions()) * 100;

                    System.out.println(
                            "Percentage : "
                                    + percentage + "%");

                    if (percentage >= 40) {

                        System.out.println(
                                "Result : PASS");

                    } else {

                        System.out.println(
                                "Result : FAIL");
                    }

                    break;

                case 2:

                    examService.showLeaderboard();

                    break;

                case 3:

                    scanner.nextLine();

                    System.out.print(
                            "\nEnter Student ID: ");

                    String searchId =
                            scanner.nextLine();

                    Student foundStudent =
                            DataStore.searchStudent(
                                    searchId);

                    if (foundStudent != null) {

                        System.out.println(
                                "\n===== STUDENT FOUND =====");

                        foundStudent.displayStudent();

                    } else {

                        System.out.println(
                                "\nStudent Not Found!");
                    }

                    break;

                case 4:

                    System.out.println(
                            "\nThank You!");

                    System.exit(0);

                    break;

                default:

                    System.out.println(
                            "\nInvalid Choice!");
            }
        }
    }
}