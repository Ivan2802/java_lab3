package items;

public non-sealed class Motorbike extends Vehicle {
    public Motorbike(String name, int speed) {
        super(name, speed);
    }
    public Motorbike(String name) {
        super(name, 60);
    }
    public Motorbike() {
        super("Motorbike");
    }
}
