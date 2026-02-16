package com.example.Employeedetails.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Employeedetails.EmployeeNotFound.EmployeeNotFoundException;
import com.example.Employeedetails.Entity.EmployeeEntity;
import com.example.Employeedetails.Repository.EmployeeRepository;

@Service
public class EmployeeService {

	private EmployeeRepository repository;
	
    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }
    
    public List<EmployeeEntity> getAllEmployees() {
        return repository.findAll();
    }
    
    public EmployeeEntity getEmployeeById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    
    public EmployeeEntity createEmployee(EmployeeEntity employee) {
        return repository.save(employee);
    }
    
    public EmployeeEntity updateEmployee(Long id, EmployeeEntity updatedEmployee) {
    	EmployeeEntity existing = repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        existing.setFirstName(updatedEmployee.getFirstName());
        existing.setLastName(updatedEmployee.getLastName());
        existing.setEmail(updatedEmployee.getEmail());
        existing.setPhoneNumber(updatedEmployee.getPhoneNumber());
        existing.setDateOfBirth(updatedEmployee.getDateOfBirth());
        existing.setDepartment(updatedEmployee.getDepartment());
        existing.setSalary(updatedEmployee.getSalary());
        existing.setAddress(updatedEmployee.getAddress());

        return repository.save(existing);
    }
    
    public void deleteEmployee(Long id) {
    	EmployeeEntity existing = repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
        repository.delete(existing);
    }
}
