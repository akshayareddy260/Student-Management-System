package com.sms.dto;

public class ClassNameAndEmail {

	private Integer className;
	private String email;
	public ClassNameAndEmail(Integer className, String email) {
		super();
		this.className = className;
		this.email = email;
	}
	public Integer getClassName() {
		return className;
	}
	public void setClassName(Integer className) {
		this.className = className;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "ClassNameAndEmail [className=" + className + ", email=" + email + "]";
	}
	
}
