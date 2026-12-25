package com.poc.liquibase.controller;

import com.poc.liquibase.entity.Employee;
import com.poc.liquibase.exception.EmployeeException;
import com.poc.liquibase.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/app/v1/employee")
public class EmployeeController {

    private final EmployeeService employeeService;
    private static final Logger log = LoggerFactory.getLogger(EmployeeController.class);

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity addEmployee(@RequestBody Employee employee) {
        employeeService.addEmployee(employee);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{empId}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable("empId") int employeeId) {
        try {
            return ResponseEntity.ok(employeeService.getEmployeeById(employeeId));
        } catch (EmployeeException ex) {
            log.error(ex.getMessage());
            return ResponseEntity.notFound().build();
        } catch (Exception ex) {
            log.error("Something went wrong while fetching Employee", ex);
            return ResponseEntity.internalServerError().build();
        }
    }

    @PatchMapping("/{empId}")
    public ResponseEntity<Employee> updateEmployee(@RequestBody Employee updatedEmployee, @PathVariable("empId") int employeeId) {
        try {
            return ResponseEntity.ok(employeeService.updateEmployee(updatedEmployee, employeeId));
        } catch (EmployeeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        try {
            return ResponseEntity.ok(employeeService.getAllEmployees());
        } catch (Exception ex) {
            log.error("Something went wrong while fetching all employees", ex);
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/{empId}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("empId") int employeeId) {

        try {
            employeeService.deleteEmployee(employeeId);
            return ResponseEntity.ok("Employee deleted successfully!");

        } catch (EmployeeException ex) {
            log.error(ex.getMessage());
            return ResponseEntity.notFound().build();

        } catch (Exception ex) {
            log.error("Something went wrong while deleting Employee", ex);
            return ResponseEntity.internalServerError().build();
        }
    }

}
