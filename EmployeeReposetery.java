package com.kodewala.streamapi.miniproj.repo;
import com.kodewala.streamapi.miniproj.model.*;
import java.util.*;
public class EmployeeReposetery {
	private List<EmployeeModal> employees=new ArrayList<EmployeeModal>();
	public EmployeeReposetery() {
		employees.add(new EmployeeModal("Karan",22,"nagpur",33000));
		 employees.add(new EmployeeModal("Rahul", 102, "Pune", 55000));
	        employees.add(new EmployeeModal("Amit", 103, "Kolkata", 35000));
	        employees.add(new EmployeeModal("Suresh", 104, "Delhi", 75000));
	        employees.add(new EmployeeModal("Harsh", 105, "Mumbai", 65000));
	        employees.add(new EmployeeModal("Rohit", 106, "Pune", 25000));
	        employees.add(new EmployeeModal("Ankit", 107, "Bengaluru", 85000));
	        employees.add(new EmployeeModal("Vikash", 108, "Delhi", 40000));
	}
	public List<EmployeeModal> getEmployees(){
		return employees;
	}
	public void addEmployees(EmployeeModal employee){
	   employees.add(employee);
	}
}