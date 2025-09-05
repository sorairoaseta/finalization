package exercise6_carmodel;

import javax.swing.JOptionPane;

public class Main {
	   public static void main(String[] args) {
	        String modelInput = JOptionPane.showInputDialog("Enter Car model:");
	        String yearInput = JOptionPane.showInputDialog("Enter Car year:");

	        int year = Integer.parseInt(yearInput);

	        Car car1 = new Car();
	        Car car2 = new Car(modelInput, year);
	        Car car3 = new Car(car2);

	        JOptionPane.showMessageDialog(null, "Default Car:\n" + car1 + "\n\n" + "User Car:\n" + car2 + "\n\n" + "Copied Car:\n" + car3);
	    }
}
