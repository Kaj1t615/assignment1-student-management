package org.example;

import java.util.Locale;

public class Main {

    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student top = null;
        for (Student s : arr) {
            if (s != null) {
                if (top == null || s.getGpa() > top.getGpa()) {
                    top = s;
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Aigerim Nurlan", "S001", "Information Technologies");
        Student s2 = new Student("Timur Kassymov", "S002", "Software Engineering");
        Student s3 = new Student("Dana Serik", "S003", "Computer Science");
        Student s4 = new Student("Arman Bolat", "S004", "Cybersecurity");
        Student s5 = new Student("Madina Alimova", "S005", "Big Data Analysis");

        s1.updateGPA(3.85);
        s1.addCredits(45);

        s2.updateGPA(3.20);
        s2.addCredits(30);

        s3.updateGPA(3.92);
        s3.addCredits(38);

        s4.updateGPA(2.95);
        s4.addCredits(27);

        s5.updateGPA(3.60);
        s5.addCredits(35);

        Student[] allStudents = {s1, s2, s3, s4, s5};

        System.out.println("=== All Students ===");
        for (Student s : allStudents) {
            System.out.println(s);
        }

        Course oopCourse = new Course("Object-Oriented Programming", "Aidana Aidynkyzy", 5);
        for (int i = 0; i < allStudents.length; i++) {
            oopCourse.addStudent(allStudents[i], i);
        }

        System.out.println("\n=== Course Summary ===");
        System.out.println(oopCourse);
        System.out.println("Average GPA: " + String.format(Locale.US, "%.2f", oopCourse.courseAverageGPA()));
        System.out.println("Highest credit student: " + oopCourse.highestCreditStudent());

        System.out.println("\n=== Array Processing ===");
        System.out.println("Top GPA student: " + getTopStudent(allStudents));
        System.out.println("Honors students count: " + countHonors(allStudents));
        System.out.println("Total credits earned: " + totalCredits(allStudents));

        System.out.println("\n=== Validation Checks ===");
        s1.updateGPA(4.7);
        s2.addCredits(-5);
        oopCourse.addStudent(s1, 10);
    }
}