package com.tutorial.mvc.controller;

import com.tutorial.mvc.dto.EmployeeRequest;
import com.tutorial.mvc.dto.EmployeeResponse;
import com.tutorial.mvc.exception.EmployeeNotFoundException;
import com.tutorial.mvc.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Controller
@ResponseBody
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/{name}/{dept}/{salary}")
    public ResponseEntity<EmployeeResponse> create(
           @RequestParam  String name,
           @PathVariable(value="dept") String department ,
           @PathVariable double salary) {
        EmployeeRequest request = new EmployeeRequest(name,department,salary);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(employeeService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> get(
       @PathVariable int id) {
        EmployeeResponse response = employeeService.getEmployee(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }


}
