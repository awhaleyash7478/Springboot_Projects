package com.example.em_project;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
public class EmpController {
//@Autowired
//EmployeeService employeeService;
private   EmployeeService employeeService;
    public EmpController(EmployeeService employeeService)
    {
        this.employeeService=employeeService;

    }
    @GetMapping("/employees")
    public ArrayList<Employee> getAllEmployees()
    {


        return employeeService.readEmployees() ;
    }
    @GetMapping("/employees/{id}")
    public Employee getEmployee(@PathVariable Long id)
    {


        return employeeService.readEmployee(id) ;
    }

    @PostMapping("/employees")
    public String createEmployee(@RequestBody Employee employee)
    {



employeeService.createEmployee(employee);

       // employees.add(employee);
        return "Saved Successfully";

    }
    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable Long id)
    {
        if(employeeService.deleteEmployee(id))
            return "Delete Successfully";
        return "Not Found";

    }

    @PutMapping("/employees/{id}")

    public String updateEmployee(@PathVariable Long id,@RequestBody Employee employee)
    {
        return employeeService.updateEmployee(id,employee);
    }

}
