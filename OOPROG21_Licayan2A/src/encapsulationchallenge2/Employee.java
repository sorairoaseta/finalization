package encapsulationchallenge2;

public class Employee {
	    private String name;
	    private double salary;

	    public Employee(String name, double salary) {
	        this.name = name;
	        this.salary = salary;
	    }

	    public void increaseSalary(double percent) {
	        salary += salary * percent / 100;
	    }

	    public String getName() {
	        return name;
	    }

	    public double getSalary() {
	        return salary;
	    }

}
