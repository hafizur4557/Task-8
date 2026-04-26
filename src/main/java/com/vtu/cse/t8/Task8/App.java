package com.vtu.cse.t8.Task8;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class App 
{
    public static void main( String[] args )
    {
    	ApplicationContext factory = new AnnotationConfigApplicationContext(Config.class);
    	
   	 /// Bean retrieved from container
        EmployeeService service = factory.getBean(EmployeeService.class);

        // Add Employees
        service.addEmployee(new Employee(1, "Rahul", "IT"));
        service.addEmployee(new Employee(2, "Amit", "HR"));
        service.addEmployee(new Employee(3, "Sara", "Finance"));

        // Display Employees
        service.displayEmployees();

        // Delete Employee
        service.deleteEmployee(2);

        // Display Again After Deletion
        service.displayEmployees();
    }

    
}
