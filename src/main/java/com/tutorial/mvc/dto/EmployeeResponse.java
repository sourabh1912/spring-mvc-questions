package com.tutorial.mvc.dto;


public record EmployeeResponse(
        int id,
        String name,
        String department,
        double salary
) {
    public double getSalary() {
        return salary;
    }

}
