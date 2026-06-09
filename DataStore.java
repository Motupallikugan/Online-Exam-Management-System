import java.util.HashMap;

public class DataStore {

    public static HashMap<String, Student>
            students = new HashMap<>();

    public static Student searchStudent(
            String studentId) {

        return students.get(studentId);
    }

    public static void displayAllStudents() {

        if(students.isEmpty()) {

            System.out.println(
                    "\nNo Students Found!");

            return;
        }

        System.out.println(
                "\n===== STUDENT RECORDS =====");

        for(Student student :
                students.values()) {

            student.displayStudent();
        }
    }
}