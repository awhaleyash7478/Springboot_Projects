package com.example.em_project;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Component
public class EmployeeServiceImp1 implements EmployeeService{
    @Autowired
    EmployeeRepository employeeRepository;



    @Override
    public String  createEmployee(Employee employee) {
        EmployeeEntity employeeEntity=new EmployeeEntity();
        BeanUtils.copyProperties(employee,employeeEntity);
        employeeRepository.save(employeeEntity);
      //  employees.add(employee);
        return "Saved Successfully";
    }

    @Override
    public ArrayList<Employee> readEmployees() {
        ArrayList <Employee> employees=new ArrayList<>();
       List<EmployeeEntity> employeesList= employeeRepository.findAll();
       for(EmployeeEntity employeeEntity:employeesList)
       {
           Employee emp=new Employee();
           emp.setName(employeeEntity.getName());
           emp.setEmail(employeeEntity.getEmail());
           emp.setId(employeeEntity.getId());
           emp.setMobno(employeeEntity.getMobno());
           employees.add(emp);
       }
       return employees;
    }

    @Override
    public boolean deleteEmployee(Long id) {

employeeRepository.deleteById(id);
//        employees.remove(id);
        return true;
    }

    @Override
    public String updateEmployee(Long id, Employee employee) {
        EmployeeEntity existingEmp=employeeRepository.findById(id).get();
        existingEmp.setName(existingEmp.getName());
        existingEmp.setEmail(existingEmp.getEmail());
        existingEmp.setMobno(existingEmp.getMobno());
        existingEmp.setId(existingEmp.getId());
        return "Updated Successfully";
    }

    @Override
    public Employee readEmployee(Long id) {
        EmployeeEntity existingEmp=employeeRepository.findById(id).get();
        Employee employee=new Employee();
        BeanUtils.copyProperties(existingEmp,employee);
        return employee;
    }


}
