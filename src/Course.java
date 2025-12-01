public class Course {
    private String courseCode;
    private String courseName;
    private int credits;
    private String lecturer;

    private static int totalCourses = 0;

    public Course(String courseCode, String courseName, int credits, String lecturer) {
        totalCourses++;
        setCourseCode(courseCode);
        setCourseName(courseName);
        setCredits(credits);
        this.lecturer = lecturer;
    }

    // Validation
    public void setCourseCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            System.out.println("❌ Error: Kode MK tidak boleh kosong!");
        } else {
            this.courseCode = code.toUpperCase();
        }
    }

    public void setCourseName(String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("❌ Error: Nama MK tidak boleh kosong!");
        } else {
            this.courseName = name;
        }
    }

    public void setCredits(int credits) {
        if (credits < 1 || credits > 4) {
            System.out.println("❌ SKS harus 1 - 4!");
        } else {
            this.credits = credits;
        }
    }

    public boolean isHeavyCourse() {
        return credits >= 3;
    }

    public void displayCourseInfo() {
        System.out.print("[" + courseCode + "] " + courseName + " (" + credits + " SKS)");
        if (isHeavyCourse()) System.out.print(" *HEAVY COURSE*");
        System.out.println(" - " + lecturer);
    }

    // Getters
    public String getCourseCode() { return courseCode; }
    public String getCourseName() { return courseName; }
    public int getCredits() { return credits; }
    public String getLecturer() { return lecturer; }

    public static int getTotalCourses() {
        return totalCourses;
    }
}