package exercise3_joptionpane;
import javax.swing.JOptionPane;

public class Main {
	public static void main(String[] args) {
		String name = JOptionPane.showInputDialog("Enter your name: ");
		String course = JOptionPane.showInputDialog("Enter your course: ");
		int year = Integer.parseInt(JOptionPane.showInputDialog("Enter your year level: "));
		String section = JOptionPane.showInputDialog("Enter your section: ");
		
		JOptionPane.showMessageDialog(null, "Name: " + name + "\n" + "Course: " 
		                             + course + "\n" + "Year & Section: " + year
		                             + section);
	}
	
}
