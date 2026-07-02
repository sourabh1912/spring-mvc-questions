package com.tutorial.mvc.dto;

import lombok.AllArgsConstructor;

//@AllArgsConstructor
public record EmployeeResponse(
        int id,
        String name,
        String department,
        double salary
) {}
