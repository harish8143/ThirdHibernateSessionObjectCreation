package com.Details;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ManagerDetails {
	
	@Id
	private int Id;
	private String Name;
	private double Salary;
	public int getId() {
		return Id;
	}
	
	public ManagerDetails() {
		System.out.println("Default Constructor...");
	}
	public ManagerDetails(int Id, String Name, double Salary) {
		System.out.println("Paramter Constructor...");
		this.Id=Id;
		this.Name=Name;
		this.Salary=Salary;
	}
	
	public void setId(int id) {
		Id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public double getSalary() {
		return Salary;
	}
	public void setSalary(double salary) {
		Salary = salary;
	}
	public void getDetails() {
		System.out.println(Id+" "+Name+" "+Salary);
	}
	

}
