package ro.mycode.app.user.exceptions;


import static ro.mycode.app.constants.ExceptionConstants.EMAIL_ALREADY_EXISTS_EXCEPTION;

public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException() {
        super(EMAIL_ALREADY_EXISTS_EXCEPTION);
    }
}