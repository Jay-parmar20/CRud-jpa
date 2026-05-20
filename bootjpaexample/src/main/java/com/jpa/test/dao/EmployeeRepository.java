package com.jpa.test.dao;

import org.springframework.data.repository.CrudRepository;

import com.jpa.test.entities.Employee;

public interface EmployeeRepository extends CrudRepository<Employee, Integer> {

}