package com.kodewala.streamapi.miniproj;
import java.util.Scanner;
import com.kodewala.streamapi.miniproj.model.*;
import com.kodewala.streamapi.miniproj.repo.*;
import com.kodewala.streamapi.miniproj.*;
import com.kodewala.streamapi.miniproj.service.*;
public class Driver {
	public static DepartmentRepo departmentRepo=new DepartmentRepo();
	public static DepartmentService departmentservice=new DepartmentService();
	public static Login login=new Login();
	public static Register register=new Register();
	static {
		System.out.println("------------------------------------------------------------------------------------------------------");
		System.out.println("------------------------------------------------------------------------------------------------------");
		System.out.println("-----------------------------WELCOME--TO--ECOMMERCE---------------------------------------------------");
		System.out.println("------------------------------------------------------------------------------------------------------");
		System.out.println("------------------------------------------------------------------------------------------------------");
	}
	public static void main(String[] args) {
		while(true) {
			System.out.println("====================================================================================================");
			System.out.println("Please enter your choice");
			System.out.println("1.Login");
			System.out.println("2. Register");
			System.out.println("3. Exit");
			Scanner sc=new Scanner(System.in);
			int choice=sc.nextInt();
			switch (choice){
			case(1):
				login.login();;
			break;
			case(2):
				register.register();
			break;
			case(3):
				System.out.println("exited------------------");
			sc.close();
			return;		
			}	
		}
	}
}
