package com.kodewala.streamapi.miniproj;
import com.kodewala.streamapi.miniproj.service.*;
import com.kodewala.streamapi.miniproj.model.*;
import com.kodewala.streamapi.miniproj.repo.*;
import java.util.Scanner;
public class User {
	public static EmployeeService empService=new EmployeeService();
public void userMenu() {
		Scanner sc=new Scanner(System.in);
		boolean isValide=true;
		System.out.println("1. Mark Attenndence");
		System.out.println("2. add Work Update");
		System.out.println("3. Delete Work");
		System.out.println("4. see salary");
		System.out.println("5. see notification");
		System.out.println("6. see birthday");
		System.out.println("7. department");
		System.out.println("8. department wise head");
		System.out.println("9. performace of this month");
		System.out.println("10. exit");
		int choise=sc.nextInt();
	while(isValide) {
		switch(choise) {
		case 1:
			
		}		
	}	
}
}