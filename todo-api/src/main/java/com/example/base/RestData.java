package com.example.base;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class RestData<T> {
    private RestStatus status;
    private T message;
    private T data;
    private LocalDateTime timestamp;

    public RestData(T data) {
        this.status = RestStatus.SUCCESS;
        this.data = data;
        this.timestamp = LocalDateTime.now();
    }

    public static RestData error(Object message) {
        return new RestData(RestStatus.FAILURE, message, null, LocalDateTime.now());
    }
}
