package com.example.Employeedetails.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Employeedetails.Entity.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {

}
