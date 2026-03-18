package com.cybersoft.jpabai2lan2.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = RuntimeException.class)
    public ResponseEntity<?> handleException(RuntimeException e) {
        Map<String, String> error = new HashMap<>();
        error.put("error", "Lỗi nghiệp vụ");
        error.put("message", e.getMessage()); // Đây chính là dòng "Sản phẩm Macbook Pro M3 không đủ"

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST); // Trả về lỗi 400 cho khách
    }




}
