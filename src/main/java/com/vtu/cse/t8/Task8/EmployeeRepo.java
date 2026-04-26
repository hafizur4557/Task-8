package com.vtu.cse.t8.Task8;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class EmployeeRepo {
	
	private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee emp) {
        employees.add(emp);
        System.out.println("Employee Added: " + emp);
    }

    public void deleteEmployee(int id) {
        employees.removeIf(emp -> emp.getId() == id);
        System.out.println("Employee with ID " + id + " deleted.");
    }

    public void displayEmployees() {
        System.out.println("\nCurrent Employees:");
        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }

}
