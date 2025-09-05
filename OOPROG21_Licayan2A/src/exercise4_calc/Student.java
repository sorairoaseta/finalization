package exercise4_calc;
import javax.swing.JOptionPane;

public class Student {
	public static void main(String[] args) {
	String name = JOptionPane.showInputDialog("Enter Student Name: ");
	String subject = JOptionPane.showInputDialog("Enter Subject: ");
	float grade = Float.parseFloat(JOptionPane.showInputDialog("Enter Grade: "));
	
	JOptionPane.showMessageDialog(null, "Student name: "
	                             + name + "\n"
	                             + "Subject: " 
	                             + subject + "\n"
			                     + "Grade: " + grade);
	
	}

}
