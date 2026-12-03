package items;


public abstract sealed class Vehicle permits Car, Motorbike {
    private int speed;
    private String name;
    public Vehicle(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }
    public Vehicle(String name) {
        this(name, 60);
    }
    public Vehicle() {
        this("Car");
    }
    public String get_name() {
        return name;
    }
    @Override 
    public String toString() {
        String res = this.getClass().getName() + " [name = " + this.name + "]";
        return res;
    }
}
