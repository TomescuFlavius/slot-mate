package ro.mycode.app.auth.exceptions;

import static ro.mycode.app.constants.ExceptionConstants.CATEGORY_NOT_FOUND_EXCEPTION;
import static ro.mycode.app.constants.ExceptionConstants.INVALID_REGISTRATION_ROLE_EXCEPTION;

public class InvalidRegistrationRoleException extends RuntimeException {
    public InvalidRegistrationRoleException() {
        super(INVALID_REGISTRATION_ROLE_EXCEPTION);
    }
}