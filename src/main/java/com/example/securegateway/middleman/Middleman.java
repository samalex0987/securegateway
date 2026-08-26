package com.example.securegateway.middleman;

import org.springframework.data.repository.CrudRepository;

import com.example.securegateway.employee.Employee;

public interface Middleman  extends CrudRepository<Employee, Integer>{
    
}
