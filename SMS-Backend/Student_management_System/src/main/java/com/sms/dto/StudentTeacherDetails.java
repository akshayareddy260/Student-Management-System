package com.sms.dto;

import com.sms.entity.Student;
import com.sms.entity.Teacher;

public class StudentTeacherDetails {

	private Student std;
	private Teacher tea;
	
	public Student getStd() {
		return std;
	}
	public void setStd(Student std) {
		this.std = std;
	}
	public Teacher getTea() {
		return tea;
	}
	public void setTea(Teacher tea) {
		this.tea = tea;
	}
	
}
