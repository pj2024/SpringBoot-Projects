package com.example.springWebApp2.service;

import com.example.springWebApp2.model.Employee;
import com.example.springWebApp2.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepo empRepo;

    public List<Employee> getEmployees() {
        return empRepo.findAll();
    }

    public Employee getEmployee(int id) {
        return empRepo.findById(Long.valueOf(id)).get();
    }

    public void updateEmployee(Employee employee) {
        empRepo.save(employee);
    }

    public void deleteEmployee(int id) {
        empRepo.deleteById(Long.valueOf(id));
    }


    public Employee addEmployee(Employee employee) {
        return empRepo.save(employee);
    }
}
