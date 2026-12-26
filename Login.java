package com.kodewala.streamapi.miniproj;
import com.kodewala.streamapi.miniproj.service.*;
import com.kodewala.streamapi.miniproj.repo.*;
import java.util.*;
public class Login {
	public static EmployeeService employeeService=new EmployeeService();
	public static Admin admin=new Admin();
	public static User user=new User();
	public void login() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name");
		String name=sc.nextLine();
		System.out.println("Enter your id");
		int id=sc.nextInt();
		boolean isValid=employeeService.LoginbyId(id, name);
		while(isValid) {
			
			System.out.println("1. You are a admin");
			System.out.println("2. You are a user");
			int choise=sc.nextInt();
			switch(choise){
			case 1:
				admin.adminMenu();
			case 2:
				user.userMenu();
			}
		}
}
	}