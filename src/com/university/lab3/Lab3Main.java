package com.university.lab3;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import com.university.models.Student;

class InvalidDataException extends Exception {
    public InvalidDataException(String message) {
        super(message);
    }
}

class StudentValidator {
    public static void validate(String firstName, String studentId) throws InvalidDataException {
        if (firstName == null || firstName.length() < 2) {
            throw new InvalidDataException("First name must be at least 2 characters");
        }
        if (!studentId.matches("^[A-Z]{2}\\d{6}$")) {
            throw new InvalidDataException("Student ID must be format XX123456");
        }
    }
}

class FileManager {
    public void saveToFile(List<Student> students, String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("firstName,lastName,studentId");
            writer.newLine();
            
            for (Student s : students) {
                writer.write(s.getFirstName() + "," + s.getLastName() + "," + s.getStudentId());
                writer.newLine();
            }
            System.out.println("  Saved " + students.size() + " students");
        }
    }
    
    public List<Student> loadFromFile(String filename) throws IOException {
        List<Student> students = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            reader.readLine(); // skip header
            
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    String[] parts = line.split(",");
                    students.add(new Student(parts[0], parts[1], parts[2]));
                }
            }
            System.out.println("  Loaded " + students.size() + " students");
        }
        
        return students;
    }
}

public class Lab3Main {
    public static void main(String[] args) {
        System.out.println("=== Lab 3: Exception Handling ===\n");
        
        // Test exceptions
        System.out.println("1. Testing InvalidDataException:");
        try {
            StudentValidator.validate("J", "CS123456");
        } catch (InvalidDataException e) {
            System.out.println("  Caught: " + e.getMessage());
        }
        
        try {
            StudentValidator.validate("John", "INVALID");
        } catch (InvalidDataException e) {
            System.out.println("  Caught: " + e.getMessage());
        }
        
        // Create students
        System.out.println("\n2. Creating students:");
        List<Student> students = new ArrayList<>();
        students.add(new Student("John", "Doe", "CS123456"));
        students.add(new Student("Jane", "Smith", "PH654321"));
        students.add(new Student("Alice", "Johnson", "MA111111"));
        System.out.println("  Created " + students.size() + " students");
        
        for (Student s : students) {
            System.out.println("    " + s);
        }
        
        // Save to file
        System.out.println("\n3. Saving to file:");
        FileManager fm = new FileManager();
        String filename = "students.csv";
        
        try {
            fm.saveToFile(students, filename);
        } catch (IOException e) {
            System.out.println("  Error: " + e.getMessage());
        }
        
        // Load from file
        System.out.println("\n4. Loading from file:");
        try {
            List<Student> loaded = fm.loadFromFile(filename);
            for (Student s : loaded) {
                System.out.println("    " + s);
            }
        } catch (IOException e) {
            System.out.println("  Error: " + e.getMessage());
        }
        
        // Test file not found
        System.out.println("\n5. Testing FileNotFoundException:");
        try {
            fm.loadFromFile("nonexistent.csv");
        } catch (FileNotFoundException e) {
            System.out.println("  Caught: File not found");
        } catch (IOException e) {
            System.out.println("  Caught: " + e.getMessage());
        }
        
        System.out.println("\n=== Lab 3 Complete ===");
    }
}
