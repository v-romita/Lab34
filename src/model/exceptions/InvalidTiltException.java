package model.exceptions;

public class InvalidTiltException extends RuntimeException {
    private final String message;
    public InvalidTiltException(String message) {
        super(message);
        this.message = message;
    }

    @Override
    public String getMessage(){
        return message;
    }
}
