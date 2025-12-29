package com.example.employee.serviceimpl;

import java.util.NoSuchElementException;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.employee.dto.Employeedto;
import com.example.employee.employee.Employee;
import com.example.employee.repo.EmployeeRepository;
import com.example.employee.service.EmployeeService;
@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository repo;
	
	@Autowired 
	private ModelMapper mapper;
	
	
	public Employeedto createEmployee(Employeedto dto) {
		repo.findByEmail(dto.getEmail()).ifPresent(
				e -> { throw new IllegalArgumentException("Email already exist");});
		
		Employee entity = mapper.map(dto, Employee.class);
		Employee saved = repo.save(entity);
		return mapper.map(saved, Employeedto.class);
	}

	
	public Employeedto getEmployee(Long id) {
	Employee e  = repo.findById(id).orElseThrow(()->new NoSuchElementException("Employee not found"));
		return mapper.map(e, Employeedto.class);
	}

	
	public Page<Employeedto> listEmployees(int page, int size, String sortBy) {
	
	return repo.findAll(PageRequest.of(page, size, Sort.by(sortBy)))
			.map(e -> mapper.map(e, Employeedto.class));
			}

	
	public Employeedto updateEmployee(Long id, Employeedto dto) {
	Employee e = repo.findById(id)	.orElseThrow
			(() -> new NoSuchElementException("No Employee found"));
	
	e.setFirstName(dto.getFirstName());
	e.setLastName(dto.getLastName());
	e.setDepartment(dto.getDepartment());
	Employee updated = repo.save(e);
		return mapper.map(updated, Employeedto.class);
		
	}

	
	public String deleteEmployee(Long id) {
		repo.deleteById(id);
		return "Employee Deleted Successfully";
		

	}

}
