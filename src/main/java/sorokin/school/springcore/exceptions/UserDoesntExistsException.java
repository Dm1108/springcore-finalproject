package sorokin.school.springcore.exceptions;

public class UserDoesntExistsException extends Exception {

    public UserDoesntExistsException(String message) {
        super(message);
    }
}
