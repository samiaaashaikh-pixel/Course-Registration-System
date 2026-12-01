import java.util.ArrayList;
import java.util.Scanner;

class Course {
    private int id;
    private String name;
    private String instructor;
    private int credits;

    public Course(int id, String name, String instructor, int credits) {
        this.id = id;
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }

    public int getId() { return id; }
    public int getCredits() { return credits; }

    public void display() {
        System.out.println(id + ". " + name + " | Instructor: " + instructor + " | Credits: " + credits);
    }
}


class Student {
    private String name;
    private ArrayList<Course> registeredCourses = new ArrayList<>();

    public Student(String name) {
        this.name = name;
    }

    public String getName() { 
        return name; }

    public void registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            System.out.println("You have already registered for this course.");
        } else {
            registeredCourses.add(course);
            System.out.println("Course registered successfully!");
        }
    }

    public void showRegisteredCourses() {
        if (registeredCourses.isEmpty()) {
            System.out.println("No courses registered yet.");
            return;
        }
        int totalCredits = 0;
        for (Course c : registeredCourses) {
            c.display();
            totalCredits += c.getCredits();
        }
        System.out.println("Total Credits: " + totalCredits);
    }
}

