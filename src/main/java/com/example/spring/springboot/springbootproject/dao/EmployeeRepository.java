package com.example.spring.springboot.springbootproject.dao;

import com.example.spring.springboot.springbootproject.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
