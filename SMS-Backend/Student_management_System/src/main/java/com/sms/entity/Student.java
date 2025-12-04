package com.sms.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer std_id;
	private String name;
	private Integer age;
	private Integer className;
	private Long mobile;
	private String email;
	
	
	private Integer marks;
	private Float attendance;
	public Student() {
		// TODO Auto-generated constructor stub
	}
	public Student(Integer std_id, String name, Integer age, Integer className, Long mobile,String email,Integer marks, Float attendance) {
		super();
		this.std_id = std_id;
		this.name = name;
		this.age = age;
		this.className = className;
		this.mobile=mobile;
		this.email=email;
		this.marks = marks;
		this.attendance = attendance;
	}
	
	public Long getMobile() {
		return mobile;
	}
	public void setMobile(Long mobile) {
		this.mobile = mobile;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Integer getStd_id() {
		return std_id;
	}
	public void setStd_id(Integer std_id) {
		this.std_id = std_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getAge() {
		return age;
	}
	public void setAge(Integer age) {
		this.age = age;
	}
	public Integer getClassName() {
		return className;
	}
	public void setClassName(Integer className) {
		this.className = className;
	}
	public Integer getMarks() {
		return marks;
	}
	public void setMarks(Integer marks) {
		this.marks = marks;
	}
	public Float getAttendance() {
		return attendance;
	}
	public void setAttendance(Float attendance) {
		this.attendance = attendance;
	}
	@Override
	public String toString() {
		return "Student [std_id=" + std_id + ", name=" + name + ", age=" + age + ", className=" + className
				+ ", mobile=" + mobile + ", email=" + email + ", marks=" + marks + ", attendance=" + attendance + "]";
	}
	 
	
	
	 
	
	
}
