package exercise6_carmodel;

public class Car {
    private String model;
    private int year;

    public Car() {
        this("Unknown", 0);
    }

    public Car(String model, int year) {
        this.model = model;
        this.year = year;
    }

    public Car(Car other) {
        this.model = other.model;
        this.year = other.year;
    }

    public String toString() {
        return "Car Model: " + model + ", Year: " + year;
    }
}