package character;

import enums.State;

public class Animal extends Entity {
    private State state;
    public Animal(String name) {
        super(name);
        this.state = State.STAND;
    }
    public State get_state() {
        return state;
    }
}
