package assignment_1.src;

public class Main {
    public static void main(String[] args) {
        Student[] students = new Student[5];
        students[0] = new Student("Artyom Pinigin", 1001, "Big Data Analytics");
        students[1] = new Student("Aruzhan Sadykova", 1002, "Software Engineering");
        students[2] = new Student("Dias Nurlanov", 1003, "Cybersecurity");
        students[3] = new Student("Madina Akhmetova", 1004, "Computer Science");
        students[4] = new Student("Timur Bekov", 1005, "Media Technologies");

        students[0].updateGPA(3.8);
        students[0].addCredits(60);
        students[1].updateGPA(3.2);
        students[1].addCredits(45);
        students[2].updateGPA(3.6);
        students[2].addCredits(75);
        students[3].updateGPA(2.9);
        students[3].addCredits(30);
        students[4].updateGPA(3.5);
        students[4].addCredits(50);

        students[1].updateGPA(5.0);
        students[3].addCredits(-10);

        System.out.println("=== Students ===");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i].toString());
        }

        Course course = new Course("Object-Oriented Programming", "Askar Khaimuldin", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }
        course.addStudent(students[0], 10);

        System.out.println();
        System.out.println("=== Course ===");
        System.out.println(course.toString());
        System.out.println("Highest credits: " + course.highestCreditStudent().toString());
        System.out.println("Average GPA: " + course.courseAverageGPA());

        System.out.println();
        System.out.println("=== Array processing ===");
        System.out.println("Top student: " + getTopStudent(students).toString());
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null || arr[i].getGpa() > top.getGpa()) {
                    top = arr[i];
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total = total + arr[i].getCredits();
            }
        }
        return total;
    }
}
