package com.poc.liquibase.servicei;

import com.poc.liquibase.entity.Employee;

public interface EmployeeServiceI {

    void addEmployee(Employee employee);

    Employee getEmployeeById(int employeeId);

    Employee updateEmployee(Employee updatedEmployee, int employeeId);
}
