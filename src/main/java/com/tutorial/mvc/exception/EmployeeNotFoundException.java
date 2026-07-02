package com.tutorial.mvc.exception;

//Custom Excetpion , Business Exception
public class EmployeeNotFoundException extends RuntimeException {

    public EmployeeNotFoundException(String message) {
        super(message);
    }
}
