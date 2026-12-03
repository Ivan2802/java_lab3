package items;

public non-sealed class Car extends Vehicle {
    public Car(String name, int speed) {
        super(name, speed);
    }
    public Car(String name) {
        super(name, 60);
    }
    public Car() {
        super("Car");
    }
}
