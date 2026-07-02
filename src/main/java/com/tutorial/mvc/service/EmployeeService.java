package com.tutorial.mvc.service;

import com.tutorial.mvc.dto.EmployeeRequest;
import com.tutorial.mvc.dto.EmployeeResponse;
import com.tutorial.mvc.exception.EmployeeNotFoundException;
import com.tutorial.mvc.model.Employee;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class EmployeeService {

    private final Map<Integer, Employee> db = new HashMap<>();

    public EmployeeResponse getEmployee(int id) {

        Employee employee = db.get(id);

        if(employee == null) {
            throw new RuntimeException("Employee not found");
        }

        return new EmployeeResponse(
                employee.getId(),
                employee.getName(),
                employee.getDepartment(),
                employee.getSalary()
        );
    }

    public EmployeeResponse create(EmployeeRequest request) {

        Employee employee = new Employee();

        employee.setId(db.size() + 1);
        employee.setName(request.name());
        employee.setDepartment(request.department());
        employee.setSalary(request.salary());

        db.put(employee.getId(), employee);
        //27983 --> Employee

        return new EmployeeResponse(
                employee.getId(),
                employee.getName(),
                employee.getDepartment(),
                employee.getSalary()
        );
    }
}
