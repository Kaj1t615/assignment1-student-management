package org.example;

public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        this.name = name;
        this.id = id;
        this.major = major;
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Error: name cannot be empty.");
            return;
        }
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            System.out.println("Error: student ID cannot be empty.");
            return;
        }
        this.id = id;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        if (major == null || major.trim().isEmpty()) {
            System.out.println("Error: major cannot be empty.");
            return;
        }
        this.major = major;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) {
            System.out.println("Error: GPA must be between 0.0 and 4.0.");
            return;
        }
        this.gpa = gpa;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            System.out.println("Error: credits cannot be negative.");
            return;
        }
        this.credits = credits;
    }

    public void addCredits(int c) {
        if (c <= 0) {
            System.out.println("Error: added credits must be positive.");
            return;
        }
        this.credits += c;
    }

    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    public boolean isHonors() {
        return this.gpa >= 3.5;
    }

    @Override
    public String toString() {
        return "Student{id='" + id
                + "', name='" + name
                + "', major='" + major
                + "', gpa=" + gpa
                + ", credits=" + credits
                + ", honors=" + isHonors() + "}";
    }
}