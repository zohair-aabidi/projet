package com.example.service;

import com.example.dto.EmployeesDto;
import java.util.List;

public interface EmployeesService {

    List<EmployeesDto> getAllEmployees();
}