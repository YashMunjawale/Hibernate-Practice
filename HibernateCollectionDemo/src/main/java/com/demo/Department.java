package com.demo;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Department")
public class Department {
	
	@Id
	@Column(name="did")
	int did;
	
	@Column(name="dname")
	String dname;
	
	@OneToMany(targetEntity = Employee.class,cascade=CascadeType.ALL)
	List<Employee> emps;
	
	public Department() {
		// TODO Auto-generated constructor stub
	}

	public Department(int did, String dname, List<Employee> emps) {
		super();
		this.did = did;
		this.dname = dname;
		this.emps = emps;
	}

	public int getDid() {
		return did;
	}

	public void setDid(int did) {
		this.did = did;
	}

	public String getDname() {
		return dname;
	}

	public void setDname(String dname) {
		this.dname = dname;
	}

	public List<Employee> getEmps() {
		return emps;
	}

	public void setEmps(List<Employee> emps) {
		this.emps = emps;
	}

	@Override
	public String toString() {
		return "Department [did=" + did + ", dname=" + dname + ", emps=" + emps + "]";
	}
	
	

}
