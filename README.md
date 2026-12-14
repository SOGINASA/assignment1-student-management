# Assignment 1: Student Management System

Simple Java program for the OOP course at AITU. It has two classes, `Student` and `Course`, and a `Main` class that tests them and does some calculations with an array of students.

## Project Overview

The goal was to practice the topics from the first lectures: data types, conditions, loops, arrays, classes, constructors, getters/setters and encapsulation.

- `Student` stores info about one student (name, id, major, GPA, credits).
- `Course` stores a course name, instructor and an array of `Student` objects.
- `Main` creates students, changes their GPA and credits, puts them into a course and prints the results.

All fields are `private`, so other classes can only work with them through methods. The setters and `updateGPA` / `addCredits` check the input, so wrong values (like GPA 5.0 or negative credits) are not saved.

## Class Descriptions

### Student

Fields: `name`, `id`, `major`, `gpa`, `credits` (all private).

Constructor takes `name`, `id` and `major`. GPA starts at `0.0` and credits at `0`.

Methods:
- getters and setters for all fields (setters check for invalid values)
- `addCredits(int c)` adds credits, only if `c` is positive
- `updateGPA(double newGPA)` sets GPA, only if it is between 0.0 and 4.0
- `isHonors()` returns `true` if GPA is 3.5 or higher
- `toString()` returns all student info as one string

### Course

Fields: `courseName`, `instructor`, `students[]` (array of `Student`).

This is composition: a course "has" students and keeps them inside its own array.

Constructor takes the course name, instructor and the size of the array.

Methods:
- `addStudent(Student s, int index)` puts a student at the given index, prints an error if the index is out of range
- `courseAverageGPA()` average GPA of all students in the course (empty places are skipped)
- `highestCreditStudent()` student with the most credits
- `toString()` short course summary

### Main

Creates 5 students, updates their GPA and credits (including a few wrong values to show the checks), adds them to a course and prints everything.

It also has three static methods for the array part:
- `getTopStudent(Student[] arr)` student with the highest GPA
- `countHonors(Student[] arr)` how many honors students
- `totalCredits(Student[] arr)` sum of all credits

## How to Compile and Run

From the `src` folder:

```
javac assignment_1/*.java
java assignment_1.Main
```

Or just run `Main` in IntelliJ IDEA.

## Screenshots

Program output:

![Program output](docs/screenshots/output.png)

## Reflection

This was my first real project in Java. Before this course I wrote in C++, so a lot of things looked familiar, but I had to learn how they work in Java almost from zero. At first my constructor didn't save anything, because I named the parameters the same as the fields and didn't use `this.`, so all students had empty names. I also got "missing return statement" in `isHonors()`, because I only returned `true` inside the `if`, and in `toString()` I tried to return every field with a separate `return`, which doesn't compile. The last problem was with packages: `Main` couldn't find `Student` and `Course` until I moved all three classes into the same package `assignment_1`. Git was the only part that wasn't new for me, I used it before.

The most useful thing I understood is why fields should be private. When the only way to change GPA or credits is through a method, I can check the value there, so the program just doesn't accept a GPA of 5.0 or negative credits. Without encapsulation any other class could put a wrong value directly into the field. Splitting the program into `Student`, `Course` and `Main` also made it easier to find mistakes, because each class does only its own job.
