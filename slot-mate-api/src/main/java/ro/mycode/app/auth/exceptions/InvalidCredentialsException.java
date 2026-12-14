package ro.mycode.app.auth.exceptions;


import static ro.mycode.app.constants.ExceptionConstants.INVALID_CREDENTIALS_EXCEPTION;

public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException() {
        super(INVALID_CREDENTIALS_EXCEPTION);
    }
}