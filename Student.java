public class Student {

    private String studentId;

    private String studentName;

    private int score;

    public Student(
            String studentId,
            String studentName) {

        this.studentId = studentId;

        this.studentName = studentName;

        this.score = 0;
    }

    public String getStudentId() {

        return studentId;
    }

    public void setStudentId(
            String studentId) {

        this.studentId = studentId;
    }

    public String getStudentName() {

        return studentName;
    }

    public void setStudentName(
            String studentName) {

        this.studentName = studentName;
    }

    public int getScore() {

        return score;
    }

    public void setScore(
            int score) {

        this.score = score;
    }

    public void displayStudent() {

        System.out.println(
                "\nStudent ID : "
                + studentId);

        System.out.println(
                "Student Name : "
                + studentName);

        System.out.println(
                "Score : "
                + score);
    }

    @Override
    public String toString() {

        return "\nStudent ID : "
                + studentId

                +

                "\nStudent Name : "
                + studentName

                +

                "\nScore : "
                + score;
    }
}