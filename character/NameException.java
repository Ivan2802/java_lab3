package character;

public class NameException extends Exception {
    private String message = "Name Error!";
    public NameException() {
        super("Not valid character's name!");
    }
    
    @Override public String getMessage() {
      return this.message;
   }
}
