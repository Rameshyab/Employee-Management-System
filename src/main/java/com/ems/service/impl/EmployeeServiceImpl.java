package com.ems.service.impl;

import com.ems.dto.EmployeeRequestDto;
import com.ems.dto.EmployeeResponseDto;
import com.ems.entity.Employee;
import com.ems.exception.DuplicateEmailException;
import com.ems.exception.ResourceNotFoundException;
import com.ems.repository.EmployeeRepository;
import com.ems.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    @Transactional
    public EmployeeResponseDto createEmployee(EmployeeRequestDto requestDto) {
        log.info("Creating new employee with email: {}", requestDto.getEmail());

        if (employeeRepository.existsByEmail(requestDto.getEmail())) {
            throw new DuplicateEmailException("An employee with email '" + requestDto.getEmail() + "' already exists");
        }

        Employee employee = mapToEntity(requestDto);
        Employee savedEmployee = employeeRepository.save(employee);

        log.info("Employee created successfully with id: {}", savedEmployee.getId());
        return mapToResponseDto(savedEmployee);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EmployeeResponseDto> getAllEmployees(Pageable pageable) {
        log.info("Fetching all employees - page: {}, size: {}", pageable.getPageNumber(), pageable.getPageSize());
        return employeeRepository.findAll(pageable).map(this::mapToResponseDto);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponseDto getEmployeeById(Long id) {
        log.info("Fetching employee with id: {}", id);
        Employee employee = findEmployeeById(id);
        return mapToResponseDto(employee);
    }

    @Override
    @Transactional
    public EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto requestDto) {
        log.info("Updating employee with id: {}", id);

        Employee existingEmployee = findEmployeeById(id);

        // Check if another employee already has this email
        if (employeeRepository.existsByEmailAndIdNot(requestDto.getEmail(), id)) {
            throw new DuplicateEmailException("Email '" + requestDto.getEmail() + "' is already in use by another employee");
        }

        existingEmployee.setEmployeeName(requestDto.getEmployeeName());
        existingEmployee.setEmail(requestDto.getEmail());
        existingEmployee.setDepartment(requestDto.getDepartment());
        existingEmployee.setSalary(requestDto.getSalary());
        existingEmployee.setJoiningDate(requestDto.getJoiningDate());

        Employee updatedEmployee = employeeRepository.save(existingEmployee);
        log.info("Employee updated successfully with id: {}", updatedEmployee.getId());

        return mapToResponseDto(updatedEmployee);
    }

    @Override
    @Transactional
    public void deleteEmployee(Long id) {
        log.info("Deleting employee with id: {}", id);
        Employee employee = findEmployeeById(id);
        employeeRepository.delete(employee);
        log.info("Employee deleted successfully with id: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EmployeeResponseDto> searchByDepartment(String department, Pageable pageable) {
        log.info("Searching employees by department: {}", department);
        return employeeRepository.findByDepartmentIgnoreCase(department, pageable)
                .map(this::mapToResponseDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EmployeeResponseDto> searchByName(String name, Pageable pageable) {
        log.info("Searching employees by name: {}", name);
        return employeeRepository.findByEmployeeNameContainingIgnoreCase(name, pageable)
                .map(this::mapToResponseDto);
    }

    // ─── Private Helpers ──────────────────────────────────────────────────────

    private Employee findEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }

    private Employee mapToEntity(EmployeeRequestDto dto) {
        Employee employee = new Employee();
        employee.setEmployeeName(dto.getEmployeeName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());
        employee.setJoiningDate(dto.getJoiningDate());
        return employee;
    }

    private EmployeeResponseDto mapToResponseDto(Employee employee) {
        return EmployeeResponseDto.builder()
                .id(employee.getId())
                .employeeName(employee.getEmployeeName())
                .email(employee.getEmail())
                .department(employee.getDepartment())
                .salary(employee.getSalary())
                .joiningDate(employee.getJoiningDate())
                .createdAt(employee.getCreatedAt())
                .updatedAt(employee.getUpdatedAt())
                .build();
    }
}
