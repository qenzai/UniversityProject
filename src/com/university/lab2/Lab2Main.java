package com.university.lab2;

enum Department {
    MATH, PHYSICS, CHEMISTRY, COMPUTER_SCIENCE, BIOLOGY
}

enum ExamType {
    MIDTERM, FINAL, QUIZ, PROJECT
}

record StudentRecord(String firstName, String lastName, String studentId) {
    public String getFullName() {
        return firstName + " " + lastName;
    }
}

record ProfessorRecord(String firstName, String lastName, Department department) {
    public String getFullName() {
        return firstName + " " + lastName;
    }
}

record CourseRecord(String title, int credits) {
    public String getWorkload() {
        return switch (credits) {
            case 1, 2 -> "Light";
            case 3, 4 -> "Standard";
            case 5, 6 -> "Moderate";
            default -> "Heavy";
        };
    }
}

record Exam(CourseRecord course, ExamType examType, int maxPoints) {
    public String getStatus() {
        return switch (examType) {
            case QUIZ -> "Quick test - " + maxPoints + " points";
            case MIDTERM -> "Midterm exam - " + maxPoints + " points";
            case FINAL -> "Final exam - " + maxPoints + " points";
            case PROJECT -> "Project - " + maxPoints + " points";
        };
    }
}

public class Lab2Main {
    public static void main(String[] args) {
        System.out.println("=== Lab 2: Records and Enums ===\n");
        
        StudentRecord s1 = new StudentRecord("John", "Doe", "CS123456");
        StudentRecord s2 = new StudentRecord("Jane", "Smith", "PH654321");
        
        System.out.println("Records - Students:");
        System.out.println("  " + s1);
        System.out.println("  Full name: " + s1.getFullName());
        
        ProfessorRecord p1 = new ProfessorRecord("Albert", "Einstein", Department.PHYSICS);
        ProfessorRecord p2 = new ProfessorRecord("Alan", "Turing", Department.COMPUTER_SCIENCE);
        
        System.out.println("\nRecords - Professors:");
        System.out.println("  " + p1);
        System.out.println("  " + p2);
        
        CourseRecord c1 = new CourseRecord("Data Structures", 4);
        CourseRecord c2 = new CourseRecord("Advanced Algorithms", 8);
        
        System.out.println("\nCourses with switch:");
        System.out.println("  " + c1 + " - Workload: " + c1.getWorkload());
        System.out.println("  " + c2 + " - Workload: " + c2.getWorkload());
        
        Exam e1 = new Exam(c1, ExamType.FINAL, 50);
        Exam e2 = new Exam(c1, ExamType.QUIZ, 10);
        
        System.out.println("\nExams:");
        System.out.println("  " + e1.getStatus());
        System.out.println("  " + e2.getStatus());

        StudentRecord s3 = new StudentRecord("John", "Doe", "CS123456");
        System.out.println("\nRecord equality:");
        System.out.println("  s1.equals(s3): " + s1.equals(s3));
        
        System.out.println("\n=== Lab 2 Complete ===");
    }
}
