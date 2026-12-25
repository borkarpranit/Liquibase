package com.poc.liquibase.service;

import com.poc.liquibase.entity.Employee;
import com.poc.liquibase.exception.EmployeeException;
import com.poc.liquibase.repository.EmployeeRepository;
import com.poc.liquibase.servicei.EmployeeServiceI;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService implements EmployeeServiceI {

    private final EmployeeRepository employeeRepository;
    private static final Logger log = LoggerFactory.getLogger(EmployeeService.class);

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public void addEmployee(Employee employee) {
        employeeRepository.save(employee);
    }

    public Employee getEmployeeById(int employeeId) {
        try {
            Optional<Employee> employee = employeeRepository.findById(employeeId);
            if (employee.isPresent()) {
                log.info("Employee: {}", employee.get());
                return employee.get();
            } else {
                log.error("Employee Not found!");
                throw new EmployeeException("Employee not found!");
            }
        } catch (IllegalArgumentException ex) {
            log.error("EmployeeId is null, please pass a valid ID");
            throw ex;
        }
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

    @Override
    public List<Employee> getAllEmployees() {
        log.info("Fetching all employees");

        List<Employee> employees = employeeRepository.findAll();

        log.info("Total employees found: {}", employees.size());

        return employees;
    }

    @Override
    public void deleteEmployee(int employeeId) {

        Optional<Employee> employee = employeeRepository.findById(employeeId);

        if (employee.isEmpty()) {
            throw new EmployeeException("Employee not found with ID: " + employeeId);
        }

        employeeRepository.deleteById(employeeId);

        log.info("Employee deleted successfully with ID: {}", employeeId);
    }

}
