package chaining3;
import javax.swing.JOptionPane;

public class LaptopTest {
    public static void main(String[] args) {
        Laptop laptop1 = new Laptop();

        String brand2 = JOptionPane.showInputDialog("Enter brand for Laptop 2:");
        Laptop laptop2 = new Laptop(brand2);

        String brand3 = JOptionPane.showInputDialog("Enter brand for Laptop 3:");
        String model3 = JOptionPane.showInputDialog("Enter model for Laptop 3:");
        Laptop laptop3 = new Laptop(brand3, model3);

        String brand4 = JOptionPane.showInputDialog("Enter brand for Laptop 4:");
        String model4 = JOptionPane.showInputDialog("Enter model for Laptop 4:");
        String priceStr4 = JOptionPane.showInputDialog("Enter price for Laptop 4:");

        double price4 = Double.parseDouble(priceStr4);

        Laptop laptop4 = new Laptop(brand4, model4, price4);

        String output = laptop1.getInfo() + "\n" +
                        laptop2.getInfo() + "\n" +
                        laptop3.getInfo() + "\n" +
                        laptop4.getInfo();

        JOptionPane.showMessageDialog(null, output);
    }
}
