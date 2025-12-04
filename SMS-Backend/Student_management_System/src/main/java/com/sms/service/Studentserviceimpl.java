package com.sms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sms.entity.Student;
import com.sms.exceptin.ResourceNotFoundException;
import com.sms.repo.StudentRepo;

@Service
public class Studentserviceimpl implements Studentservice {

	@Autowired
	private StudentRepo sr;
	@Override
	public Student createStudent(Student s) {
		// TODO Auto-generated method stub
		return sr.save(s);
	}
	 
	@Override
	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		return sr.findAll();
	}

	@Override
	public void deleteStudent(Integer id) {
		// TODO Auto-generated method stub
		Student st = sr.findById(id).orElseThrow(()-> new ResourceNotFoundException("Student","id",id));
		sr.delete(st);
	}

	@Override
	public Student getStudentById(Integer id) {
		// TODO Auto-generated method stub
		Student st=sr.findById(id).orElseThrow(()-> new ResourceNotFoundException("Student","id",id));
		return st;
	}

	@Override
	public List<Student> getStudentByClass(Integer className) {
		// TODO Auto-generated method stub
		List<Student> st = sr.findByclassName(className);
		return st;
	}

	@Override
	public Student updateStudent(Integer id,Student s) {
		// TODO Auto-generated method stub
		Student st = sr.findById(id).orElseThrow(()-> new ResourceNotFoundException("Student","id",id));
		st.setName(s.getName());
		st.setAge(s.getAge());
		st.setMobile(s.getMobile());
		return sr.save(st);
	}

	@Override
	public Student adminUpdateStudent(Integer id, Integer className,String email) {
		// TODO Auto-generated method stub
		Student st = sr.findById(id).orElseThrow(()-> new ResourceNotFoundException("Student","id",id));
		st.setClassName(className);
		st.setEmail(email);
		return sr.save(st);
	}

	@Override
	public Student marksAndAttendanceUpdate(Integer id, Integer marks,Float attendance) {
		// TODO Auto-generated method stub
		Student st = sr.findById(id).orElseThrow(()-> new ResourceNotFoundException("Student","id",id));
		st.setMarks(marks);
		st.setAttendance(attendance);
		return sr.save(st);
	}

}
