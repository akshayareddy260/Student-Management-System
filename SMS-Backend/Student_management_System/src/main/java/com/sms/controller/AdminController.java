package com.sms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sms.dto.ClassNameAndEmail;
import com.sms.entity.Student;
import com.sms.entity.Teacher;
import com.sms.service.Studentservice;
import com.sms.service.Teacherservice;

@RestController
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	private Teacherservice ts;
	@Autowired
	private Studentservice ss;
	
	@PostMapping("/students")
	public Student createStudents(@RequestBody Student s) {
		return ss.createStudent(s);
	}
	@GetMapping("/studentdata")
	public List<Student> getDatas(){
		return ss.getAllStudents();
	}
	@GetMapping("/student/{className}")
	public List<Student> getStudentByclass(@PathVariable Integer className){
		return ss.getStudentByClass(className);
	}
	@DeleteMapping("/studentdata/{id}")
	public void deleteStudentdata(@PathVariable Integer id) {
		ss.deleteStudent(id);
	}
	@PutMapping("/update/{id}")
	public Student UpdateStudent(@PathVariable Integer id , @RequestBody ClassNameAndEmail dto) {
		return ss.adminUpdateStudent(id, dto.getClassName(),dto.getEmail());
	}
	@PostMapping("/teacher")
	public 	Teacher createTeachers(@RequestBody Teacher t) {
		return ts.createTeacher(t);
	}
	@GetMapping("/teacherdata")
	public List<Teacher> getDatat(){
		return ts.getData();
	}
	@DeleteMapping("teacherdata/{id}")
	public void deleteTeacherData(@PathVariable Integer id) {
		ts.deleteTeacher(id);
	}
	@GetMapping("/teacher/{classAssign}")
	public List<Teacher> getTeacherByClass(@PathVariable Integer classAssign){
		return ts.getByClassAssigned(classAssign);
	}

}
