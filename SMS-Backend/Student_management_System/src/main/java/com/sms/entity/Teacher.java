package com.sms.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Teacher {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer Tea_id;
	private String tname;
	private Integer classAssign;
	private String subject;
	
	 
	public Teacher() {
		// TODO Auto-generated constructor stub
	}


	public Teacher(Integer tea_id, String tname, Integer classAssign, String subject) {
		super();
		Tea_id = tea_id;
		this.tname = tname;
		this.classAssign = classAssign;
		this.subject = subject;
	}


	public Integer getTea_id() {
		return Tea_id;
	}


	public void setTea_id(Integer tea_id) {
		Tea_id = tea_id;
	}


	public String getTname() {
		return tname;
	}


	public void setTname(String tname) {
		this.tname = tname;
	}


	public Integer getClassAssign() {
		return classAssign;
	}


	public void setClassAssign(Integer classAssign) {
		this.classAssign = classAssign;
	}


	public String getSubject() {
		return subject;
	}


	public void setSubject(String subject) {
		this.subject = subject;
	}


	@Override
	public String toString() {
		return "Teacher [Tea_id=" + Tea_id + ", tname=" + tname + ", classAssign=" + classAssign + ", subject="
				+ subject + "]";
	}
	
	
	
	
}
