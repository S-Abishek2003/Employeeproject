package com.example.Employeedetails.ExceptionHandling;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.Employeedetails.EmployeeNotFound.EmployeeNotFoundException;

public class HandlingException {
	 @ExceptionHandler(EmployeeNotFoundException.class)
	    public ResponseEntity<String> handleNotFound(EmployeeNotFoundException ex) {
	        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
	    }

	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<String> handleGeneral(Exception ex) {
	        return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
	    }
}
