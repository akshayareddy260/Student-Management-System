package com.sms.service;

import java.util.List;

import com.sms.entity.Student;

public interface Studentservice {

	public Student createStudent(Student s);
	public List<Student> getAllStudents();
	public void deleteStudent(Integer id);
	public Student getStudentById(Integer id);
	public List<Student> getStudentByClass(Integer className);
	public Student updateStudent(Integer id,Student s); 
	public Student adminUpdateStudent(Integer id,Integer className,String email);
	public Student marksAndAttendanceUpdate(Integer id,Integer marks,Float attendance);
}
