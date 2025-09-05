package encapsulationchallenge2;

import javax.swing.JOptionPane;

public class Main {
	 public static void main(String[] args) {
	        String name = JOptionPane.showInputDialog("Enter Employee Name:");
	        String salaryStr = JOptionPane.showInputDialog("Enter Employee Salary:");
	        String percentStr = JOptionPane.showInputDialog("Enter Percentage Increase:");

	        double salary = Double.parseDouble(salaryStr);
	        double percent = Double.parseDouble(percentStr);

	        Employee emp = new Employee(name, salary);
	        emp.increaseSalary(percent);

	        JOptionPane.showMessageDialog(null,
	            "Employee: " + emp.getName() +
	            "\nUpdated Salary: " + (int)emp.getSalary());
	    }
}
