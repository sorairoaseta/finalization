package chaining1;
import javax.swing.JOptionPane;

public class StudentTest {
	public static void main(String[] args) {
	    Student student1 = new Student();
	    
	    String name1 = JOptionPane.showInputDialog("Enter name:");
	    Student student2 = new Student(name1);
	    
	    String name2 = JOptionPane.showInputDialog("Enter name:");
	    String grade = JOptionPane.showInputDialog("Enter grade:");
	    Student student3 = new Student(name2, grade);

	    String output = student1.getInfo() + "\n" +
	                    student2.getInfo() + "\n" +
	                    student3.getInfo();

	    JOptionPane.showMessageDialog(null, output);
	}

}
