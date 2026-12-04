package place;

import java.util.ArrayList;

import enums.ItemState;

public class Barn extends Place {
    private Door door;
    public Barn(String name, int position) {
        super(name, position);
        this.door = new Door("дверь", ItemState.OPEN);
    }
    public Barn(String name, int position, ArrayList<?> content) {
        this(name, position);
        this.content = new ArrayList<>();
        this.door = new Door("дверь", ItemState.OPEN);
    }
    public ItemState get_state() {
        return door.get_state();
    }
    public String phrase(ItemState state) {
        return state.getMessage();
    }
    public void tell_state() {
        tell(phrase(this.get_name()), phrase(door.get_name()), phrase(door.get_state()));
    }
    public void open() {
        door.set_state(ItemState.OPEN);
    }
    public void close() {
        door.set_state(ItemState.CLOSE);
    }

    public class Door {
        private String name;
        private  ItemState state;
        public Door(String name, ItemState state) {
            this.name = name;
            this.state = state;
        }
        public void set_state(ItemState state) {
            this.state = state;
        }
        public ItemState get_state() {
            return state;
        }
        public String get_name() {
            return name;
        }
    }
}
