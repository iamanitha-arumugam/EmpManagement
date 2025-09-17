package com.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.employee.model.Employee;
import com.employee.service.EmployeeService;

@RestController
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeservice;
	
	@GetMapping("/employee")
	public List<Employee> getAllEmployee(){
		return employeeservice.getAllEmpList();
	}
	
	@PostMapping("/employee")
	public String saveEmployee(@RequestBody Employee emp){
		employeeservice.saveEmployee(emp);
	return "Added successfully";
		
	}
	
	@PostMapping("/employee/{id}")
	public Employee findEmployeeById(@PathVariable("id") int id) {
		return employeeservice.findEmpById(id);
	}
	
	@PutMapping("/employee")
	public String updateEmployee(@RequestBody Employee emp){
		employeeservice.updateEmp(emp);
	return "Updated successfully";
		
	}
	
	@DeleteMapping("/employee/{id}")
	public String deleteById(@PathVariable int id) {
		 employeeservice.deleteEmpById(id);
		 return "deleted By id successfully";
	}
	
	@DeleteMapping("/employee")
	public String deleteAllEmp() {
		employeeservice.deleteAllEmployee();
		return "deleted all Employee";
	}
}
