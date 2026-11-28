package enums;

public enum ItemState {
    CLOSE("закрыто"),
    OPEN("открыто");

    private String message;
    ItemState(String message) {
        this.message = message;
    }
    public String getMessage() {
        return message;
    }
}
