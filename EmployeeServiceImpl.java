package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.EmployeeDao;
import com.codegnan.dao.EmployeeDaoImpl;
import com.codegnan.exceptions.EmployeeNotFoundException;
import com.codegnan.model.Employee;

public class EmployeeServiceImpl implements EmployeeService{
	EmployeeDao employeeDao = new EmployeeDaoImpl();
	
	
	@Override
	public void addEmployee(Employee employee) {
		employeeDao.save(employee);
		
	}

	@Override
	public List<Employee> getAllEmployees() {
		
		return employeeDao.findAll();
	}

	@Override
	public Employee getEmployee(int id) throws EmployeeNotFoundException {
		
		
		
		return employeeDao.findById(id);
	}

	@Override
	public Employee updateEmployee(Employee employee) throws EmployeeNotFoundException {
		
		return employeeDao.update(employee);
	}

	@Override
	public void deleteEmployee(int id) throws EmployeeNotFoundException {
		
		employeeDao.deleteById(id);
	}
		
}
