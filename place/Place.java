package place;

import log.Tellable;

public class Place implements Tellable {
    private String name;
    private int position;
    protected Object[] content;
    public Place(String name) {
        this(name, 0);
    }
    public Place(String name, int position) {
        this.name = name;
        this.position = position;
    }
    public Place(String name, int position, Object... content) {
        this(name, position);
        this.content = content;
    }
    public int get_position() {
        return position;
    }
    public String get_name() {
        return name;
    }
    public Object[] get_content() {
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
