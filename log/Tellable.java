package log;

public interface Tellable {
    public abstract void tell(String... ps);
    public abstract String phrase(String s);
}
