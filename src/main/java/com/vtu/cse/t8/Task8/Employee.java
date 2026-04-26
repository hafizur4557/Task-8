package com.vtu.cse.t8.Task8;


public class Employee {

	private int id;
    private String name;
    private String department;

    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public int getId() { 
    	return id; }

    @Override
    public String toString() {
        return "Employee [ID=" + id + ", Name=" + name + 
               ", Department=" + department + "]";
    }

	
}
