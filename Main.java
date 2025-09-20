package com.codegnan.overloading;

public class Main {

	public static void main(String[] args) {
		Employee emp1=new Manager("Alice",90000,"HR");
		emp1.displayDetails();
		Employee emp2=new Developer("Alice2",90000,"HR");
		emp2.displayDetails();
		
		
	}

}
