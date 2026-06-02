package com.ems.service;

import com.ems.dto.EmployeeRequestDto;
import com.ems.dto.EmployeeResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeService {

    EmployeeResponseDto createEmployee(EmployeeRequestDto requestDto);

    Page<EmployeeResponseDto> getAllEmployees(Pageable pageable);

    EmployeeResponseDto getEmployeeById(Long id);

    EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto requestDto);

    void deleteEmployee(Long id);

    Page<EmployeeResponseDto> searchByDepartment(String department, Pageable pageable);

    Page<EmployeeResponseDto> searchByName(String name, Pageable pageable);
}
