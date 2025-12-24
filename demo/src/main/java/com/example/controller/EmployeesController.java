package com.example.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.example.dto.EmployeesDto;
import com.example.service.EmployeesService;

import lombok.AllArgsConstructor;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@AllArgsConstructor
public class EmployeesController {
    
    private final EmployeesService service;

    @GetMapping
    public ResponseEntity<List<EmployeesDto>> getAllEmployees() {
        List<EmployeesDto> employees = service.getAllEmployees();
        return ResponseEntity.ok(employees);
    }
}
