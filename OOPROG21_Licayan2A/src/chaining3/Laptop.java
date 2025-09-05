package chaining3;;

public class Laptop {
    String brand;
    String model;
    double price;

    Laptop() {
        this("Unknown", "Unknown", 0.0);
    }

    Laptop(String brand) {
        this(brand, "Unknown", 0.0);
    }

    Laptop(String brand, String model) {
        this(brand, model, 0.0);
    }

    Laptop(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    String getInfo() {
        return "Brand: " + brand + ", Model: " + model + ", Price: " + price;
    }
}
