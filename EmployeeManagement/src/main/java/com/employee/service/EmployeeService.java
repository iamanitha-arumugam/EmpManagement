package com.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.model.Employee;
import com.employee.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository employeerepository;
	
	public List<Employee> getAllEmpList(){
		return employeerepository.findAll();
	}
	public void saveEmployee(Employee emp) {
		employeerepository.save(emp);
	}

	public Employee findEmpById(int id) {
		return employeerepository.findById(id).orElse(new Employee());
	}
	
	public void updateEmp(Employee emp) {
		employeerepository.save(emp);
	}
	public void deleteEmpById(int id) {
		 employeerepository.deleteById(id);
	}
	
	public void deleteAllEmployee() {
		employeerepository.deleteAll();
	}
}
