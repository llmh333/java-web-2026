package org.hit.backend.base.web.v1;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RestData<T> {

    private RestStatus status;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T message;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T data;

    private LocalDateTime timestamp;

    public RestData(T data) {
        this.status = RestStatus.SUCCESS;
        this.data = data;
        this.timestamp = LocalDateTime.now();
    }

    public static <T> RestData<T> successWithMessage(T message) {
        return new RestData<>(RestStatus.SUCCESS, message, null, LocalDateTime.now());
    }

    public static <T> RestData<T> error(T message) {
        return new RestData<>(RestStatus.ERROR, message, null, LocalDateTime.now());
    }
}
