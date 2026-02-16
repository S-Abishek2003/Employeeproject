package com.example.Employeedetails.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.Employeedetails.Entity.EmployeeEntity;
import com.example.Employeedetails.Service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	
	private EmployeeService service;
	
	 public EmployeeController(EmployeeService service) 
	 {
	        this.service = service;
     }
	 
	 @GetMapping
	    public List<EmployeeEntity> getAllEmployees() {
	        return service.getAllEmployees();
	    }
	 
	 @GetMapping("/{id}")
	    public EmployeeEntity getEmployeeById(@PathVariable Long id) {
	        return service.getEmployeeById(id);
	    }
	 
	  @PostMapping
	    @ResponseStatus(HttpStatus.CREATED)
	    public EmployeeEntity createEmployee(@RequestBody EmployeeEntity employee) {
	        return service.createEmployee(employee);
	    }
	  
	  @PutMapping("/{id}")
	    public EmployeeEntity updateEmployee(@PathVariable Long id, @RequestBody EmployeeEntity employee) {
	        return service.updateEmployee(id, employee);
	    }
	  
	    @DeleteMapping("/{id}")
	    @ResponseStatus(HttpStatus.NO_CONTENT)
	    public void deleteEmployee(@PathVariable Long id) {
	        service.deleteEmployee(id);
	    }

	 
	 
}
