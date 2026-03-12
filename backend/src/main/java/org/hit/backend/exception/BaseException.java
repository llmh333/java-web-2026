package org.hit.backend.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public abstract class BaseException extends RuntimeException {
    private String message;
    private String[] params;
    private HttpStatus status;

    public BaseException(String message, String[] params, HttpStatus status) {
        this.message = message;
        this.params = params;
        this.status = status;
    }

    public BaseException(String message, HttpStatus status) {
        this.message = message;
        this.status = status;
    }

    public BaseException(String message) {
        this.message = message;
        this.status = HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
