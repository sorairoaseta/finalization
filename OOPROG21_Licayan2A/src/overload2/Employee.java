package overload2;

public class Employee {
    String name;
    double salary;

    Employee() {
        this("Not Assigned", 0.0);
    }

    Employee(String name) {
        this(name, 0.0);
    }

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    String getInfo() {
        return "Name: " + name + ", Salary: " + salary;
    }
}
