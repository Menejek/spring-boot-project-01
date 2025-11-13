package com.example.spring.springboot.springbootproject.service;

import com.example.spring.springboot.springbootproject.dao.EmployeeRepository;
import com.example.spring.springboot.springbootproject.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> allEmployees = employeeRepository.findAll();
        return allEmployees;
    }

    @Override
    public void saveEmployee(Employee employee) {
        employeeRepository.save(employee);
    }

    @Override
    public Employee getEmployee(int id) {
        Employee emp = null;
        Optional<Employee> employee = employeeRepository.findById(id);
        if (employee.isPresent()) {
            emp = employee.get();
        }
        return emp;
    }

    @Override
    public void deleteEmployee(int id) {
        employeeRepository.deleteById(id);
    }
}
