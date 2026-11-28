package enums;

public enum State {
    SIT("сидеть"),
    STAND("стоять"),
    CLING("зацеплять"),
    STARVE("голодать"),
    FULL("сытый");

    private String message;
    State(String message){
        this.message = message;
    }
    public String getMessage() {
        return message;
    }
}
