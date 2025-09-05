package overload2;
import javax.swing.JOptionPane;

public class EmployeeTest {
    public static void main(String[] args) {
        Employee emp1 = new Employee();

        String name1 = JOptionPane.showInputDialog("Enter name for Employee 2:"); // enter John
        Employee emp2 = new Employee(name1);

        String name2 = JOptionPane.showInputDialog("Enter name for Employee 3:"); // enter Alice
        double salary = Double.parseDouble(JOptionPane.showInputDialog("Enter salary for Employee 3:")); // enter 50000
        Employee emp3 = new Employee(name2, salary);

        String output = emp1.getInfo() + "\n" +
                        emp2.getInfo() + "\n" +
                        emp3.getInfo();

        JOptionPane.showMessageDialog(null, output);
    }
}
