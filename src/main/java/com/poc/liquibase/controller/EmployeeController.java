package com.poc.liquibase.controller;

import com.poc.liquibase.entity.Employee;
import com.poc.liquibase.exception.EmployeeException;
import com.poc.liquibase.service.EmployeeService;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/app/v1/employee")
@Tag(
        name = "Employee Management",
        description = "Employee CRUD APIs for demonstrating Liquibase database migrations"
)
public class EmployeeController {

    private final EmployeeService employeeService;
    private static final Logger log = LoggerFactory.getLogger(EmployeeController.class);

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @Operation(
            summary = "Add Employee",
            description = "Create a new employee record"
    )
    @PostMapping
    public ResponseEntity addEmployee(@RequestBody Employee employee) {
        employeeService.addEmployee(employee);
        return ResponseEntity.ok().build();
    }

    @Operation(
            summary = "Get Employee By ID",
            description = "Fetch employee details using employee ID"
    )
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

    @Operation(
            summary = "Update Employee",
            description = "Update existing employee details using employee ID"
    )
    @PatchMapping("/{empId}")
    public ResponseEntity<Employee> updateEmployee(@RequestBody Employee updatedEmployee, @PathVariable("empId") int employeeId) {
        try {
            return ResponseEntity.ok(employeeService.updateEmployee(updatedEmployee, employeeId));
        } catch (EmployeeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(
            summary = "Get All Employees",
            description = "Fetch all employee records from the database"
    )
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        try {
            return ResponseEntity.ok(employeeService.getAllEmployees());
        } catch (Exception ex) {
            log.error("Something went wrong while fetching all employees", ex);
            return ResponseEntity.internalServerError().build();
        }
    }

    @Operation(
            summary = "Delete Employee",
            description = "Delete an employee record using employee ID"
    )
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
