package sorokin.school.springcore.exceptions;

public class AccountDoesntExistsException extends Exception {
    public AccountDoesntExistsException(String message) {
        super(message);
    }
}
