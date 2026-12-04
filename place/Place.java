package place;

import log.Tellable;
import java.util.ArrayList;

public class Place implements Tellable {
    private String name;
    private int position;
    public ArrayList<Object> content;
    public ArrayList<Object> past_content = new ArrayList<>();
    public Place(String name) {
        this(name, 0);
    }
    public Place(String name, int position) {
        this.name = name;
        this.position = position;
    }
    public Place(String name, int position, ArrayList<?> content) {
        this(name, position);
        this.content = new ArrayList<>(content);
    }
    public int get_position() {
        return position;
    }
    public String get_name() {
        return name;
    }
    public ArrayList<Object> get_content() {
        return content;
    }

    @Override public void tell(String... ps) {
        for (String s : ps) {
            System.out.print(s + " ");
        }
        System.out.println();
    }
    public String phrase(String name) {
        return name;
    }
}
