package com.codegnan.overloading;

public class Manager extends Employee {
	String department;
	
	
	public Manager(String name,double salary,String department) {
		this.name=name;
		this.salary=salary;
		this.department=department;
	}
    //overriding
	public void  diaplayDetails() {
		System.out.println("manager details");
		System.out.println("name :"+name);
		System.out.println("salary: "+salary);
		System.out.println("department :"+department);
	}

	

}
