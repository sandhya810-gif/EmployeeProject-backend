package com.sss.springboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sss.springboot.dto.employees;
import com.sss.springboot.repository.EmployeesRepository;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeesRepository repository;
	
	public List<employees> getAll(){
		return repository.findAll();
	}
	
	public employees save(employees Employees) {
		return repository.save(Employees);
	}
	
	public employees update(employees Employees) {
		return repository.save(Employees);
	}
	
	public employees getByID(Long id) {
		return repository.findById(id).orElse(null);
	}
	
	public void delete(Long id) {
		repository.deleteById(id);
	}

}
