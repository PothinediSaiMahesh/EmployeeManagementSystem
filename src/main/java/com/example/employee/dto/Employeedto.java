package com.example.employee.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employeedto {

	
	private Long id;
	
	private String firstName;
	
	private String lastName;
	
	private String email;
	
	private String department;
	
	private LocalDate dateOfjoining;

	
	
}
