package com.sms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sms.entity.Teacher;
import com.sms.exceptin.ResourceNotFoundException;
import com.sms.repo.TeacherRepo;

@Service
public class Teacherserviceimpl implements Teacherservice{

	@Autowired
	private TeacherRepo tr;
	@Override
	public Teacher createTeacher(Teacher t) {
		// TODO Auto-generated method stub
		return tr.save(t);
	}
	@Override
	public List<Teacher> getData() {
		// TODO Auto-generated method stub
		return tr.findAll();
	}
	@Override
	public void deleteTeacher(Integer id) {
		// TODO Auto-generated method stub
		Teacher tt= tr.findById(id).orElseThrow(()-> new ResourceNotFoundException("Teacher","id",id));
		tr.delete(tt);
	}
	@Override
	public Teacher getTeacherById(Integer id) {
		// TODO Auto-generated method stub
		Teacher tt= tr.findById(id).orElseThrow(()-> new ResourceNotFoundException("Teacher","id",id));
		
		return tt;
	}
	@Override
	public List<Teacher> getByClassAssigned(Integer classAssign) {
		// TODO Auto-generated method stub
		List<Teacher> t=tr.findByclassAssign(classAssign);
		return t;
	}

}
