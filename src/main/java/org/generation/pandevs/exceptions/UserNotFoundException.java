package org.generation.pandevs.exceptions;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(Long id) {
        super ("Not found user with id:" + id);
    }
}
