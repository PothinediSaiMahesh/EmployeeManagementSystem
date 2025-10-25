package com.example.employee.service;

import org.springframework.data.domain.Page;

import com.example.employee.dto.Employeedto;

public interface EmployeeService {
	
	Employeedto createEmployee(Employeedto dto);
	
	Employeedto getEmployee(Long id);
	
	Page<Employeedto> listEmployees(int page,int size,String sortBy);
	
	Employeedto updateEmployee(Long id, Employeedto dto);
	
	String deleteEmployee(Long id);

}
