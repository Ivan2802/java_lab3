package character;

import java.util.Random;

import enums.*;

public abstract class Entity {
    private String name;
    private int position;
    private int speed;
    protected Entity(String name) {
        this.name = name;
        this.position = 0;
        this.speed = new Random().nextInt(10, 70);
    }
    public int get_speed() {
        return speed;
    }
    public String get_name() {
        return name;
    }
    public int get_position() {
        return position;
    }
    public void change_position(int offset) {
        position += offset;
    }
    public void set_position(int pos) {
        position=pos;
    }
    public abstract State get_state();
    public void set_name(String name) {
        try {
            if (name == null || name == "" || !(name instanceof String)) {
                throw new NameException();
            }
        } catch (NameException e) {
            System.err.println(e.getMessage());
        }
        this.name = name;
    }
    @Override
    public int hashCode() {
        return name.hashCode();
    }
    @Override
    public String toString() {
        String res = this.getClass().getName() + " [name = " + this.name + "]";
        return res;
    }
    @Override
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Entity)) {
            return false;
        }
        Entity o_con = (Entity) obj;
        return this.name == o_con.name;
    }
}

