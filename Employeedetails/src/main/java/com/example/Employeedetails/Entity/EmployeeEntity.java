package com.example.Employeedetails.Entity;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "employees")
public class EmployeeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private Double salary;
    private String address;  
    private String department;
    private String email;

   
    public Long getId()
    { 
    	return id; 
    }
    
    public void setId(Long id)
    {
    	this.id = id;
    }

    public String getFirstName()
    {
    	return firstName; 
    }
    
    public void setFirstName(String firstName) 
    {
    	this.firstName = firstName;
    }

    public String getLastName()
    {
    	return lastName; 
    }
    public void setLastName(String lastName) 
    {
    	this.lastName = lastName;
    }

    public String getPhoneNumber()
    {
    	return phoneNumber; 
    }
    
    public void setPhoneNumber(String phoneNumber)
    {
    	this.phoneNumber = phoneNumber;
    }

    public LocalDate getDateOfBirth()
    {
    	return dateOfBirth;
    }
    public void setDateOfBirth(LocalDate dateOfBirth) 
    {
    	this.dateOfBirth = dateOfBirth;
    }

    public Double getSalary() 
    {
    	return salary;
    }
    
    public void setSalary(Double salary) 
    {
    	this.salary = salary;
    }

    public String getAddress()
    {
    	return address;
    }
    public void setAddress(String address)
    {
    	this.address = address; 
    }

    public String getDepartment()
    {
    	return department; 
    }
    public void setDepartment(String department) 
    {
    	this.department = department;
    }

    public String getEmail()
    {
    	return email;
    }
    public void setEmail(String email) 
    {
    	this.email = email;
    }
}
