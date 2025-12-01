public class Main {
    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("============================================");

        // Students
        Student s1 = new Student("John Doe", "Teknik Informatika", 2021);
        Student s2 = new Student("Jane Smith", "Sistem Informasi", 2022);
        Student s3 = new Student("Bob Wilson", "Teknik Informatika", 2020);

        s1.updateGPA(3.65);
        s2.updateGPA(3.85);
        s3.updateGPA(2.85);

        // Courses
        Course c1 = new Course("CS101", "Pemrograman Dasar", 3, "Pak Budi");
        Course c2 = new Course("CS102", "Struktur Data", 4, "Bu Ani");
        Course c3 = new Course("MTK201", "Kalkulus II", 3, "Pak Joko");
        Course c4 = new Course("ENG101", "English for IT", 2, "Miss Linda");

        // Grades
        Grade g1 = new Grade(s1, c1, 85);
        Grade g2 = new Grade(s1, c2, 78);
        Grade g3 = new Grade(s2, c1, 92);
        Grade g4 = new Grade(s2, c4, 88);
        Grade g5 = new Grade(s3, c3, 65);
        Grade g6 = new Grade(s3, c1, 70);

        System.out.println("============================================");
        System.out.println("DAFTAR MAHASISWA");
        System.out.println("============================================");
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
        System.out.println("Total Mahasiswa: " + Student.getTotalStudents());

        System.out.println("\n============================================");
        System.out.println("DAFTAR MATA KULIAH");
        System.out.println("============================================");
        c1.displayCourseInfo();
        c2.displayCourseInfo();
        c3.displayCourseInfo();
        c4.displayCourseInfo();
        System.out.println("Total Mata Kuliah: " + Course.getTotalCourses());

        System.out.println("\n============================================");
        System.out.println("DAFTAR NILAI MAHASISWA");
        System.out.println("============================================");
        g1.displayGrade();
        g2.displayGrade();
        g3.displayGrade();
        g4.displayGrade();
        g5.displayGrade();
        g6.displayGrade();

        System.out.println("\n============================================");
        System.out.println("STATISTIK SISTEM");
        System.out.println("============================================");

        Student top = s1;
        if (s2.getGpa() > top.getGpa()) top = s2;
        if (s3.getGpa() > top.getGpa()) top = s3;

        System.out.println("Mahasiswa dengan GPA Tertinggi: " +
                top.getName() + " (" + top.getGpa() + ")");
    }
}