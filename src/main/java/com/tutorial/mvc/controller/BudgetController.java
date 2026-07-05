package com.tutorial.mvc.controller;

import com.tutorial.mvc.dto.EmployeeRequest;
import com.tutorial.mvc.dto.EmployeeResponse;
import com.tutorial.mvc.exception.EmployeeNotFoundException;
import com.tutorial.mvc.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Controller
@ResponseBody
@RequestMapping("/budget")
public class BudgetController {

    private final EmployeeService employeeService;

    public BudgetController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getSalary(
       @PathVariable int id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(employeeService.getEmployee(id));
    }


}
