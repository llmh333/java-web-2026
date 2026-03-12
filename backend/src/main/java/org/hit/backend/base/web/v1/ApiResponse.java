package org.hit.backend.base.web.v1;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ApiResponse {

    public static ResponseEntity<RestData<?>> success(Object data) {
        return success(HttpStatus.OK, data);
    }

    public static ResponseEntity<RestData<?>> success(HttpStatus status, Object data) {
        return new ResponseEntity<>(new RestData<>(data), status);
    }

    public static ResponseEntity<RestData<?>> error(HttpStatus status, Object message) {
        return new ResponseEntity<>(RestData.error(message), status);
    }
}
