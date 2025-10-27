class Car {
    String brand;
    String model;
    double price;

    Car(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Car [Brand=" + brand + ", Model=" + model + ", Price=" + price + "]";
    }
}

public class CarDetails {
    public static void main(String[] args) {
        Car car = new Car("Tesla", "Model S", 89999.99);
        System.out.println(car); // calls toString()
        System.out.println("Class Name: " + car.getClass().getName());
    }
}
