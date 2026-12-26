package com.kodewala.streamapi.miniproj.model;
public class EmployeeModal {
	private String name;
	private int id;
	private String address;
	private long salary;
	public EmployeeModal(String name, int id, String address, long salary) {
		super();
		this.name = name;
		this.id = id;
		this.address = address;
		this.salary = salary;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public long getSalary() {
		return salary;
	}
	public void setSalary(long salary) {
		this.salary = salary;
	}
	
	public String toString() {
		return  "name = " + name + " id = " + id +" address = " + address +" salary = " + salary;
	}
}
