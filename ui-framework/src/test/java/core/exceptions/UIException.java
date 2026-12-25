package core.exceptions;


public class UIException extends FrameworkException {

    public UIException(String message) {
        super(message);
    }

    public UIException(String message, Throwable cause) {
        super(message, cause);
    }
}
