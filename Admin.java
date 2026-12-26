package com.kodewala.streamapi.miniproj;
import com.kodewala.streamapi.miniproj.model.*;
import com.kodewala.streamapi.miniproj.repo.*;
import com.kodewala.streamapi.miniproj.service.*;
import java.util.*;
public class Admin {
	public static EmployeeService empService=new EmployeeService();
	public void adminMenu() {
		Scanner sc=new Scanner(System.in);
		Random rand=new Random();
		boolean isValid=true;
		while(isValid) {
		System.out.println("1. See all employees");
		System.out.println("2. add employee");
		System.out.println("3. delete employees");
		System.out.println("4. see the employee with highest payment");
		System.out.println("5. delete add employees to the PIP programe");
		System.out.println("6. Promeote employee");
		System.out.println("7. department wise performance");
		System.out.println("8. department wise head");
		System.out.println("9. lowest performing department");
		System.out.println("10. exit");
		System.out.println("Enter your choise");
		int choise=sc.nextInt();
		switch(choise) {
		case 1:
			empService.getAllEmployees();
			break;
		case 2:
			System.out.println("Enter the name");
			String namee=sc.next();
			System.out.println("Enter the address");
			String address=sc.next();
			System.out.println("enter the salary");
			long salary=sc.nextLong();
			int id=rand.nextInt(199);
			empService.addEmployees(namee, id, address, salary);
			System.out.println("Added successfull."+"Please note down the id "+id);
			break;
		case 10:
			isValid=false;
			System.out.println("Admin Exited");
			System.exit(0);
		}
		}
	}
}