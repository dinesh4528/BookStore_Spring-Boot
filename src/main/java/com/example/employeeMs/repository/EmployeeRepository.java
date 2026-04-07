package com.example.employeeMs.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employeeMs.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
