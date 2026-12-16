package com.demo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="student")
public class student {
	
	@Id
	@Column(name="id")
	int id;
	
	@Column(name="name")
	String name;
	
	@Column(name="attendance")
	double attendance;
	
	
	public student() {
		// TODO Auto-generated constructor stub
	}


	public student(int id, String name, double attendance) {
		super();
		this.id = id;
		this.name = name;
		this.attendance = attendance;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public double getAttendance() {
		return attendance;
	}


	public void setAttendance(double attendance) {
		this.attendance = attendance;
	}


	@Override
	public String toString() {
		return "student [id=" + id + ", name=" + name + ", attendance=" + attendance + "]";
	}
	
	

}
