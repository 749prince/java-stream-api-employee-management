package com.kodewala.streamapi.miniproj.service;
import com.kodewala.streamapi.miniproj.repo.*;
import com.kodewala.streamapi.miniproj.model.*;
public class EmployeeService {
	public static EmployeeReposetery empRepo=new EmployeeReposetery();
	public boolean LoginbyId(int id,String name) {
		boolean isValidee=empRepo.getEmployees().stream().filter(e->e.getId()==id).anyMatch(emp->emp.getName().equalsIgnoreCase(name));
		if(isValidee) {
			System.out.println("Login successfull");
			return true;
		}
		else {
			System.out.println("Please enter a valid if or name");
		}
		return false;
	}
	public void registerEmployee(String name, int id, String address, long salary) {
		EmployeeModal employee=new EmployeeModal(name,id,address,salary);
		empRepo.addEmployees(employee);
		System.out.println("Registration done successfull");
	}
	public void getAllEmployees() {
		empRepo.getEmployees().stream().forEach(e->System.out.println(e));
	}
	public void addEmployees(String namee, int id , String address, long salary) {
		
		EmployeeModal employee=new EmployeeModal(namee,id,address,salary);
		empRepo.addEmployees(employee);
	}
}