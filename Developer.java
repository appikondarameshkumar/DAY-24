package com.codegnan.overloading;

public class Developer extends Employee {
        String programmingLanguage;
        public Developer(String name,double salary,String programmingLanguage) {
        	this.name=name;
        	this.salary=salary;
        	this.programmingLanguage=programmingLanguage;
        }
	
        public void diaplayDetails() {
        	System.out.println("Developer: "+Developer);
        	System.out.println("Salary:"+salary);
        	System.out.println("Name:"+name);
        	System.out.println("P"+programmingLanguage);
        	
        }
        
        


	}


