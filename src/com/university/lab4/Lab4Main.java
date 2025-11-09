package com.university.lab4;

import java.util.*;
import java.util.stream.Collectors;

record StudentRecord(String firstName, String lastName, String studentId, int year) implements Comparable<StudentRecord> {
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    @Override
    public int compareTo(StudentRecord other) {
        return this.studentId.compareTo(other.studentId);
    }
}

record CourseRecord(String title, int credits) implements Comparable<CourseRecord> {
    @Override
    public int compareTo(CourseRecord other) {
        return this.title.compareTo(other.title);
    }
}

class Repository<T extends Comparable<T>> {
    private List<T> items = new ArrayList<>();
    
    public void add(T item) {
        items.add(item);
    }
    
    public List<T> getAll() {
        return new ArrayList<>(items);
    }
    
    public void sortNatural() {
        Collections.sort(items);
    }
    
    public void sort(Comparator<T> comparator) {
        items.sort(comparator);
    }
    
    public int size() {
        return items.size();
    }
}

class StudentRepository extends Repository<StudentRecord> {
    public List<StudentRecord> findByYear(int year) {
        return getAll().stream()
            .filter(s -> s.year() == year)
            .collect(Collectors.toList());
    }
    
    public Map<Integer, Long> countByYear() {
        return getAll().stream()
            .collect(Collectors.groupingBy(StudentRecord::year, Collectors.counting()));
    }
    
    public List<String> getAllNames() {
        return getAll().stream()
            .map(StudentRecord::getFullName)
            .collect(Collectors.toList());
    }
}

class CourseRepository extends Repository<CourseRecord> {
    public int getTotalCredits() {
        return getAll().stream()
            .mapToInt(CourseRecord::credits)
            .sum();
    }
    
    public double getAverageCredits() {
        return getAll().stream()
            .mapToInt(CourseRecord::credits)
            .average()
            .orElse(0.0);
    }
}

public class Lab4Main {
    public static void main(String[] args) {
        System.out.println("=== Lab 4: Generics & Stream API ===\n");
        
        // Generic Repository
        System.out.println("1. Generic Repository:");
        StudentRepository studentRepo = new StudentRepository();
        studentRepo.add(new StudentRecord("John", "Doe", "CS123456", 2020));
        studentRepo.add(new StudentRecord("Jane", "Smith", "PH654321", 2021));
        studentRepo.add(new StudentRecord("Bob", "Johnson", "MA111111", 2020));
        System.out.println("  Added " + studentRepo.size() + " students");
        
        // Comparable - Natural sorting
        System.out.println("\n2. Comparable - Natural sorting by studentId:");
        studentRepo.sortNatural();
        studentRepo.getAll().forEach(s -> System.out.println("  " + s));
        
        // Comparator - Custom sorting
        System.out.println("\n3. Comparator - Sort by lastName:");
        studentRepo.sort(Comparator.comparing(StudentRecord::lastName));
        studentRepo.getAll().forEach(s -> System.out.println("  " + s));
        
        // Stream API - Filter
        System.out.println("\n4. Stream API - Filter by year 2020:");
        studentRepo.findByYear(2020)
            .forEach(s -> System.out.println("  " + s));
        
        // Stream API - Map
        System.out.println("\n5. Stream API - Map to names:");
        studentRepo.getAllNames()
            .forEach(name -> System.out.println("  " + name));
        
        // Stream API - Count
        System.out.println("\n6. Stream API - Count by year:");
        studentRepo.countByYear()
            .forEach((year, count) -> System.out.println("  " + year + ": " + count + " students"));
        
        // Courses
        System.out.println("\n7. Course Repository:");
        CourseRepository courseRepo = new CourseRepository();
        courseRepo.add(new CourseRecord("Data Structures", 4));
        courseRepo.add(new CourseRecord("Algorithms", 5));
        courseRepo.add(new CourseRecord("Databases", 3));
        
        System.out.println("  Total credits: " + courseRepo.getTotalCredits());
        System.out.println("  Average credits: " + courseRepo.getAverageCredits());
        
        // Method references
        System.out.println("\n8. Method references:");
        courseRepo.getAll().stream()
            .map(CourseRecord::title)
            .forEach(System.out::println);
        
        System.out.println("\n=== Lab 4 Complete ===");
    }
}
