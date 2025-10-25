package com.example.employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee.dto.Employeedto;
import com.example.employee.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
@Validated
public class EmployeeController {
	
	@Autowired
	private EmployeeService service;
	@PostMapping()
	public ResponseEntity<Employeedto> create(@Valid @RequestBody Employeedto dto){
		return ResponseEntity.ok(service.createEmployee(dto));
		
	}
	@GetMapping("/{id}")
	public ResponseEntity<Employeedto> getEmpoyee(@PathVariable Long id){
		return ResponseEntity.ok(service.getEmployee(id));
		
	}
   @GetMapping("/get")
   public ResponseEntity<Page<Employeedto>> list(
		   @RequestParam(defaultValue = "0") int page,
		   @RequestParam(defaultValue = "10") int size,
		   @RequestParam(defaultValue = "id") String sortBy
		   
		   ){
			return ResponseEntity.ok(service.listEmployees(page, size, sortBy));
	}
   @PutMapping("/{id}")
   public ResponseEntity<Employeedto> update(@PathVariable Long id,@RequestBody Employeedto dto){
	   
  return ResponseEntity.ok(service.updateEmployee(id, dto));
	
	   
   }
   @DeleteMapping("/{id}")
   public ResponseEntity<String> deleteEmployee(@PathVariable Long id){
	   service.deleteEmployee(id);
	return ResponseEntity.noContent().build();
	   
   }
	
	
	
	
	
	
	
	
	
	
	

}
