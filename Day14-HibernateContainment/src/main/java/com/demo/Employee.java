package com.demo;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="employeeContainment")

public class Employee {
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="empId")
	int empId;
	
	@Column(name="empName")
	String empName;
	
	@Column(name="salary")
	float salary;
	
	@Embedded
	Address postal;

	public Employee() {
		// TODO Auto-generated constructor stub
	}

	public Employee( String empName, float salary, Address postal) {
		super();
		//this.empId = empId;
		this.empName = empName;
		this.salary = salary;
		this.postal = postal;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public float getSalary() {
		return salary;
	}

	public void setSalary(float salary) {
		this.salary = salary;
	}

	public Address getPostal() {
		return postal;
	}

	public void setPostal(Address postal) {
		this.postal = postal;
	}

	@Override
	public String toString() {
	    return "Employee [empId=" + empId
	            + ", empName=" + empName
	            + ", salary=" + salary
	            + ", postal=" + postal + "]";
	}
	
	
	
}
