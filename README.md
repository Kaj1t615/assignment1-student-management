# OOP Assignment 1
# Assignment 1: Object-Oriented Student Management System

## A. Project Overview
This is a small Java console program for managing student records and a course. It has three classes in the `org.example` package: `Student`, `Course`, and `Main`.

The goal was to practice basic Java syntax together with OOP principles like classes, constructors, encapsulation, arrays of objects, and composition.

## B. Class Descriptions

### Student
Represents one student. All fields are `private` so they cannot be changed directly outside the class:
- `name` (`String`): full name of the student
- `id` (`String`): student ID
- `major` (`String`): academic program
- `gpa` (`double`): current GPA (0.0 to 4.0)
- `credits` (`int`): earned credits

The constructor `Student(String name, String id, String major)` sets the basic info and starts `gpa` at `0.0` and `credits` at `0`.

Methods:
- Getters and setters for all fields, with simple checks against empty text, negative credits, or GPA outside 0.0-4.0.
- `addCredits(int c)`: adds `c` to the current credits if it is positive.
- `updateGPA(double newGPA)`: updates the GPA using the setter check.
- `isHonors()`: returns `true` if `gpa >= 3.5`.
- `toString()`: prints student details in one line.

### Course
Stores info about a course (`courseName`, `instructor`) and uses composition to hold an array of `Student` objects (`private Student[] students`).

The constructor `Course(String courseName, String instructor, int size)` sets the name, instructor, and array size (if the size is negative, it sets it to `0`).

Methods:
- `addStudent(Student s, int index)`: puts a student into the array after checking that the student is not `null` and the index is valid.
- `courseAverageGPA()`: calculates the average GPA of enrolled students. Skips `null` slots and returns `0.0` if the course is empty.
- `highestCreditStudent()`: returns the student with the most credits, or `null` if no one is enrolled.
- `toString()`: shows course name, instructor, number of enrolled students, capacity, and rounded average GPA.

### Main
Runs the program. It creates five students, updates their GPA and credits, prints them, adds them to a `Course` object, and checks a few invalid inputs (like GPA `4.7`, negative credits, and index `10`).

It also has three `static` methods for working with a `Student[]` array:
- `getTopStudent(Student[] arr)`: finds the student with the highest GPA.
- `countHonors(Student[] arr)`: counts how many students have honors status.
- `totalCredits(Student[] arr)`: sums up the credits of all students.

## C. Instructions to Compile and Run

Because the project uses Maven folder structure (`src/main/java/org/example/`), run these commands from the root folder:

```bash
javac -d out src/main/java/org/example/*.java
java -cp out org.example.Main
```

If the `.java` files are in a single folder without a `package` line:

```bash
javac *.java
java Main
```

You can also just open the project in IntelliJ IDEA and run `Main.java` (`Shift + F10`).

## D. Screenshots

Console output of the program:

![Program Output](docs/screenshots/output.png)

## E. Reflection
Switching from C++ to Java for this assignment was mostly straightforward, but a few things caught me off guard. The main one was how object arrays work. Writing `new Student[5]` only creates empty `null` slots, so I had to add `null` checks in `Course` and in the `Main` methods to avoid `NullPointerException`. Also, not having header files or `#include` felt unusual at first, since Java just sees other classes inside the same package automatically.

Using encapsulation made sense once I added the validation checks. Keeping fields `private` and changing them through setters or methods like `addCredits()` stops bad values (like a GPA above 4.0 or negative credits) from getting into the object. Splitting the code into `Student`, `Course`, and `Main` also kept things easier to read and debug compared to keeping everything in one file with separate arrays.