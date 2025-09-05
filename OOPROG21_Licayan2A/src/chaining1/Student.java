package chaining1;

public class Student {
    String name;
    String grade;

    Student() {
        this("No Name", "Not Assigned");
    }

    Student(String name) {
        this(name, "Not Assigned");
    }

    Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
    }

    String getInfo() {
        return "Name: " + name + ", Grade: " + grade;
    }
}
