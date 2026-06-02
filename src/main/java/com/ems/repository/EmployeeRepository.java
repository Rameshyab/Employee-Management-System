package com.ems.repository;

import com.ems.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Check for duplicate email (excluding a specific employee by id)
    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    // Search by department (case-insensitive, with pagination)
    Page<Employee> findByDepartmentIgnoreCase(String department, Pageable pageable);

    // Search by name containing the keyword (case-insensitive, with pagination)
    Page<Employee> findByEmployeeNameContainingIgnoreCase(String name, Pageable pageable);

    // Optional: get by email
    Optional<Employee> findByEmail(String email);
}
