package com.example.crud_docker_demo.exception;


public class NotFoundException extends RuntimeException {
    public NotFoundException(String msg) { super(msg); }
}