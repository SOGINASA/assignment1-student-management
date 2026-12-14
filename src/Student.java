package assignment_1.src;

public class Student {
    private String name;
    private int id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, int id, String major) {
        this.name = name;
        this.id = id;
        this.major = major;
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCredits() {
        return credits;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("Invalid name");
        } else {
            this.name = name;
        }
    }

    public void setId(int id) {
        if (id <= 0) {
            System.out.println("Invalid id: " + id);
        } else {
            this.id = id;
        }
    }

    public void setMajor(String major) {
        if (major == null || major.isEmpty()) {
            System.out.println("Invalid major");
        } else {
            this.major = major;
        }
    }

    public void setGpa(double gpa) {
        updateGPA(gpa);
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            System.out.println("Invalid credits: " + credits);
        } else {
            this.credits = credits;
        }
    }

    public void addCredits(int c) {
        if (c <= 0) {
            System.out.println("Invalid credits: " + c);
        } else {
            credits = credits + c;
        }
    }

    public void updateGPA(double newGPA) {
        if (newGPA < 0 || newGPA > 4.0) {
            System.out.println("Invalid GPA: " + newGPA);
        } else {
            gpa = newGPA;
        }
    }

    public boolean isHonors() {
        return gpa >= 3.5;
    }

    public String toString() {
        return "Student{name=" + name + ", id=" + id + ", major=" + major
                + ", gpa=" + gpa + ", credits=" + credits + "}";
    }
}