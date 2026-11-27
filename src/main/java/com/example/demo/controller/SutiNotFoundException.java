package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class SutiNotFoundException extends RuntimeException {
    public SutiNotFoundException(Integer id) {
        super("A sütemény nem található: " + id);
    }
}
