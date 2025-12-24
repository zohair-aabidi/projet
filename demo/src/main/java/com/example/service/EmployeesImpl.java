package com.example.service;

import org.springframework.stereotype.Service;
import com.example.model.Employees;
import com.example.dto.EmployeesDto;
import com.example.repository.EmployeesRepository;
import lombok.AllArgsConstructor;
import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class EmployeesImpl implements EmployeesService {
    
    // Injection avec constructeur
    private final EmployeesRepository repository;

    private EmployeesDto mapToDto(Employees employee) {
        EmployeesDto dto = new EmployeesDto();
        dto.setId(employee.getId());
        dto.setNom(employee.getNom());
        dto.setEmail(employee.getEmail());
        return dto;
    }

    @Override
    public List<EmployeesDto> getAllEmployees() {
        return repository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }
}
