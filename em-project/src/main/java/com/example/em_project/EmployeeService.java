package com.example.em_project;

import java.util.ArrayList;

public interface EmployeeService {
    String createEmployee(Employee employee);
    ArrayList<Employee> readEmployees();
    boolean deleteEmployee(Long id);
    String updateEmployee(Long id,Employee employee);

    Employee readEmployee(Long id);
}
