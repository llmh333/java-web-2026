package org.hit.backend.exception;

import lombok.RequiredArgsConstructor;
import org.hit.backend.base.web.v1.ApiResponse;
import org.hit.backend.base.web.v1.RestData;
import org.hit.backend.constant.ErrorMessage;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final MessageSource messageSource;

    @ExceptionHandler(BaseException.class)
    public ResponseEntity<RestData<?>> handleBaseException(BaseException e) {
        String message = messageSource.getMessage(e.getMessage(), e.getParams(), LocaleContextHolder.getLocale());
        return ApiResponse.error(e.getStatus(), message);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<RestData<?>> handleException(Exception e) {
        String message = messageSource.getMessage(ErrorMessage.Common.INTERNAL_ERROR, null, LocaleContextHolder.getLocale());
        return ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR, message);
    }
}
