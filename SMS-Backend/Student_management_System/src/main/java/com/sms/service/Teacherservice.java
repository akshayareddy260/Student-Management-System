package com.sms.service;

import java.util.List;

import com.sms.entity.Teacher;

public interface Teacherservice {

	public Teacher createTeacher(Teacher t);
	public List<Teacher> getData();
	public void deleteTeacher(Integer id);
	public Teacher getTeacherById(Integer id);
	public List<Teacher> getByClassAssigned(Integer classAssign);
}
