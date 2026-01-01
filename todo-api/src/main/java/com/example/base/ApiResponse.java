package com.example.base;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ApiResponse {

    public static ResponseEntity<?> success(Object data) {
        return success(data, HttpStatus.OK);
    }

    public static ResponseEntity<?> success(Object data, HttpStatus httpStatus) {
        RestData<?> restData = new RestData<>(data);
        return new ResponseEntity<>(restData, httpStatus);
    }

    public static ResponseEntity<?> error(Object message, HttpStatus httpStatus) {
        RestData<?> restData = RestData.error(message);
        return new ResponseEntity<>(restData, httpStatus);
    }
}
