package com.vtu.cse.t8.Task8;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EmployeeService {
	
	
	
	@Autowired
	private EmployeeRepo repository;

    public void addEmployee(Employee emp) {
        repository.addEmployee(emp);
    }

    public void deleteEmployee(int id) {
        repository.deleteEmployee(id);
    }

    public void displayEmployees() {
        repository.displayEmployees();
    }

}
