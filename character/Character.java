package character;

import interfaces.Movable;
import interfaces.Seeable;
import interfaces.Clingable;
import interfaces.Eatable;
import items.Vehicle;
import log.Tellable;
import place.Place;
import time.DayTime;

import java.util.ArrayList;

import enums.*;
import items.Meal;

public class Character extends Entity implements  Movable, Clingable, Tellable, Eatable, Seeable {
    private State state;
    public Character(String name) {
        super(name);
        this.state = State.STAND;
    }
    public Character(String name, State state) {
        super(name);
        if (state == null) {
            this.state = State.STAND;
        } else {
            this.state = state;
        }
    }
    public State get_state() {
        return state;
    }
    public void go(Place p) {
        float time = Math.abs((float)p.get_position() - (float)this.get_position())/(float)this.get_speed();
        tell(phrase(this.get_name()), phrase("идти"), phrase(p.get_name()), phrase("speed:"), phrase(this.get_speed()), phrase("time:"), phrase(time));
        this.set_position(p.get_position());
        // if (p.get_content() != null) {
        //     if (p.get_content()[0] instanceof Meal) {
        //         eat();
        //     }
        // }
        ArrayList<Object> content = p.get_content();
        if (content != null) {
            for (Object item : content) {
                if (item instanceof Meal) {
                    eat();
                    p.content.remove(0);
                    break;
                }
            }
        }
    }
    public void pull(Vehicle v) {
        tell(phrase(this.get_name()), phrase("тащить"), phrase(v.get_name()));
         
    }
    public void put(Vehicle v) {
        tell(phrase(this.get_name()), phrase(state.getMessage()), phrase(v.get_name()));
         
    }
    public void sit() {
        state = State.SIT;
        tell(phrase(this.get_name()), phrase(state.getMessage()));
         
    }
    public void sit(Vehicle place) {
        state = State.SIT;
        tell(phrase(this.get_name()), phrase(state.getMessage()), phrase(place.get_name()));
    }
    public void cling(Vehicle v) {
        tell(phrase(this.get_name()), phrase(State.CLING.getMessage()), phrase(v.get_name()));
    }
    public void tell(String... ps) {
        DayTime.time_passed();
        for (String s : ps) {
            System.out.print(s + " ");
        }
        System.out.println();
    }
    public String phrase(State state) {
        return state.getMessage();
    }
    public String phrase(String name) {
        return name;
    }
    public String phrase(int n) {
        return Integer.toString(n);
    }
    public String phrase(float n) {
        return Float.toString(n);
    }
    public void starve() {
        state = State.STARVE;
        tell(phrase(this.get_name()), phrase(state));
    }
    public void eat() {
        state = State.FULL;
        tell(phrase(this.get_name()), phrase(state));
    }
    public void see(Place p) {
        StringBuilder content = new StringBuilder();
        if (p.get_content() == null) {
            content.append("ничего не видит");
        } else {
            content.append("видит ");
            for (Object o : p.get_content()) {
                if (o instanceof Meal) {
                    o = (Meal)o;
                }
                content.append(o.toString());
                content.append(" ");
            }
        }
        tell(phrase(this.get_name()), phrase(content.toString()));
    }
    public void climb(Place p) {
        tell(phrase(this.get_name()), phrase("перелезать"), phrase(p.get_name()));
    }
    public void climb() {}
    public void put() {}
    public void pull() {}
    public void go() {}
    public void cling() {}
}
