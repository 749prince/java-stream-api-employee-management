package com.kodewala.streamapi.miniproj;
import com.kodewala.streamapi.miniproj.model.EmployeeModal;
import com.kodewala.streamapi.miniproj.service.*;
import java.util.*;
public class Register {
	public static EmployeeService empService=new EmployeeService();
	Scanner sc=new Scanner(System.in);
	Random rand=new Random();
	public void register() {
		System.out.println("Enter the name");
		String name=sc.nextLine();
		int id=rand.nextInt(1001);
		System.out.println("Enter your address");
		String address=sc.nextLine();
		System.out.println("Enter your salary");
		long salary=sc.nextLong();
		empService.registerEmployee(name,id,address,salary);
	}
}