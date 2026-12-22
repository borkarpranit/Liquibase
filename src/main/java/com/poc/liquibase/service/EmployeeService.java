package com.poc.liquibase.service;

import com.poc.liquibase.entity.Employee;
import com.poc.liquibase.exception.EmployeeException;
import com.poc.liquibase.repository.EmployeeRepository;
import com.poc.liquibase.servicei.EmployeeServiceI;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmployeeService implements EmployeeServiceI {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public void addEmployee(Employee employee) {
        employeeRepository.save(employee);
    }

    public Employee getEmployeeById(int employeeId) {
        return employeeRepository.findById(employeeId).get();
    }

    public Employee updateEmployee(Employee updatedEmployee, int employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElse(null);

        if(employee == null)
            throw new EmployeeException("Employee Not Found");

        Optional.ofNullable(updatedEmployee).ifPresent(emp -> {
            if(emp.getCompany() != null) {
                employee.setCompany(emp.getCompany());
            }
            if(emp.getEmail() != null) {
                employee.setEmail(emp.getEmail());
            }
            if(emp.getName() != null) {
                employee.setName(emp.getName());
            }
        });

        return employee;
    }

}
