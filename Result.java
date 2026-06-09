public class Result {

    private String studentId;

    private String studentName;

    private int score;

    public Result(
            String studentId,
            String studentName,
            int score) {

        this.studentId = studentId;

        this.studentName = studentName;

        this.score = score;
    }

    public String getStudentId() {

        return studentId;
    }

    public String getStudentName() {

        return studentName;
    }

    public int getScore() {

        return score;
    }

    public void setScore(int score) {

        this.score = score;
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