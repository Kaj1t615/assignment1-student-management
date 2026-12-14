package org.example;

public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size < 0) {
            System.out.println("Error: course size cannot be negative. Setting size to 0.");
            this.students = new Student[0];
        } else {
            this.students = new Student[size];
        }
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: cannot add a null student.");
            return;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Error: index " + index + " is out of bounds.");
            return;
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;

        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public Student highestCreditStudent() {
        Student best = null;

        for (Student s : students) {
            if (s != null) {
                if (best == null || s.getCredits() > best.getCredits()) {
                    best = s;
                }
            }
        }

        return best;
    }

    @Override
    public String toString() {
        int enrolled = 0;
        for (Student s : students) {
            if (s != null) {
                enrolled++;
            }
        }
        double avg = Math.round(courseAverageGPA() * 100.0) / 100.0;
        return "Course: " + courseName
                + " | Instructor: " + instructor
                + " | Enrolled: " + enrolled + "/" + students.length
                + " | Average GPA: " + avg;
    }
}