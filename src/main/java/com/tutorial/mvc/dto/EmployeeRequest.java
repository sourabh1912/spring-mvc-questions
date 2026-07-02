package com.tutorial.mvc.dto;

public record EmployeeRequest(
        String name,
        String department,
        double salary
) {}
