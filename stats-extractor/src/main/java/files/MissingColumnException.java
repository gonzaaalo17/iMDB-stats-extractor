package files;

public class MissingColumnException extends Exception{

    public MissingColumnException(String message) {
        super("Missing relevant column: " + message);
    }
}
