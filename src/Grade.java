public class Grade {
    private Student student;
    private Course course;
    private double score;
    private String letterGrade;

    public Grade(Student student, Course course, double score) {
        this.student = student;
        this.course = course;
        this.score = score;
        calculateLetterGrade();
    }

    public void calculateLetterGrade() {
        if (score >= 85-100) letterGrade = "A";
        else if (score >= 80) letterGrade = "A-";
        else if (score >= 75) letterGrade = "B+";
        else if (score >= 70) letterGrade = "B";
        else if (score >= 65) letterGrade = "B-";
        else if (score >= 60) letterGrade = "C+";
        else if (score >= 55) letterGrade = "C";
        else if (score >= 50) letterGrade = "D";
        else letterGrade = "E";
    }

    public double getGradePoint() {
        switch (letterGrade) {
            case "A": return 4.0;
            case "A-": return 3.7;
            case "B+": return 3.3;
            case "B": return 3.0;
            case "B-": return 2.7;
            case "C+": return 2.3;
            case "C": return 2.0;
            case "D": return 1.0;
            default: return 0.0;
        }
    }

    public void displayGrade() {
        System.out.println(student.getName() + " - " + course.getCourseName());
        System.out.println("Nilai: " + score + " | Grade: " + letterGrade +
                " | Point: " + getGradePoint() + " | Status: " +
                (isPassing() ? "LULUS ✓" : "TIDAK LULUS ✗"));
        System.out.println("--------------------------------------------");
    }

    public boolean isPassing() {
        return getGradePoint() >= 2.0;
    }

    public String getLetterGrade() { return letterGrade; }
}