package model.exceptions;

public class BottleEmptyException extends Exception {
    private final String message;
    public BottleEmptyException(String message) {
        super(message);
        this.message = message;
    }
    @Override public String getMessage(){
        return message;
    }
}
