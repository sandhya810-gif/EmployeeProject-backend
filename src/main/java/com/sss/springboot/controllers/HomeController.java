package com.sss.springboot.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sss.springboot.dto.employees;
import com.sss.springboot.service.EmployeeService;
@CrossOrigin(origins = "http://localhost:3003")
@RestController
@RequestMapping("/employees")
public class HomeController {
	
	@Autowired
	private EmployeeService service; 
	
	@GetMapping("/all")
	public List<employees> getAll(){
		return service.getAll();
	}
	
	@PostMapping("/save")
	public employees save(@RequestBody employees Employees) {
		return service.save(Employees);
	}
	
	
	@PutMapping("/{id}")
	public employees update(@PathVariable Long id,@RequestBody employees Employees) {

	    Employees.setId(id);
	    return service.update(Employees);
	}
	
	@GetMapping("/{id}")
	public employees getByID(@PathVariable Long id) {
		return service.getByID(id);
	}
	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.delete(id);
		return "successfully deleted";
	}
	

}
