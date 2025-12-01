public class Student {
    private String studentId;
    private String name;
    private String major;
    private int enrollmentYear;
    private double gpa;

    private static int totalStudents = 0;

    // Default Constructor
    public Student() {
        totalStudents++;
        this.studentId = String.format("STD%03d", totalStudents);
        this.name = "Unknown";
        this.major = "Unknown";
        this.enrollmentYear = 2020;
        this.gpa = 0.0;
    }

    // Parameterized Constructor
    public Student(String name, String major, int enrollmentYear) {
        totalStudents++;
        this.studentId = String.format("STD%03d", totalStudents);
        setName(name);
        setMajor(major);
        setEnrollmentYear(enrollmentYear);
        this.gpa = 0.0;
    }

    // ================= VALIDATION ===================
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println(" Error: Nama tidak boleh kosong!");
        } else {
            this.name = name;
        }
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public void setEnrollmentYear(int enrollmentYear) {
        if (enrollmentYear < 2015 || enrollmentYear > 2025) {
            System.out.println(" Error: Tahun masuk harus antara 2015 - 2025!");
        } else {
            this.enrollmentYear = enrollmentYear;
        }
    }

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) {
            System.out.println("❌ GPA harus 0.0 - 4.0!");
        } else {
            this.gpa = gpa;
        }
    }

    // Update GPA
    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    public String getStudentStatus() {
        if (gpa >= 3.5) return "Cumlaude";
        if (gpa >= 3.0) return "Sangat Memuaskan";
        if (gpa >= 2.5) return "Memuaskan";
        return "Perlu Peningkatan";
    }

    public int getStudyDuration() {
        return 2025 - this.enrollmentYear;
    }

    // Display
    public void displayInfo() {
        System.out.println("[" + studentId + "] " + name);
        System.out.println("Jurusan       : " + major);
        System.out.println("Tahun Masuk   : " + enrollmentYear);
        System.out.println("GPA           : " + gpa);
        System.out.println("Status        : " + getStudentStatus());
        System.out.println("Lama Kuliah   : " + getStudyDuration() + " tahun");
        System.out.println("--------------------------------------------");
    }

    // Getters
    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getMajor() { return major; }
    public int getEnrollmentYear() { return enrollmentYear; }
    public double getGpa() { return gpa; }

    // Static
    public static int getTotalStudents() {
        return totalStudents;
    }
}