package com.sms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sms.dto.MarksAndAttendance;
import com.sms.entity.Student;
import com.sms.entity.Teacher;
import com.sms.service.Studentservice;
import com.sms.service.Teacherservice;

@RestController
@RequestMapping("/teacher")
public class TeacherController {

	@Autowired
	private Teacherservice ts;
	@Autowired
	private Studentservice ss;
	
	@GetMapping("/student/{className}")
	public List<Student> getStudentByclass(@PathVariable Integer className){
		return ss.getStudentByClass(className);
	}
	@GetMapping("/{id}")
	public Teacher getTeacher(@PathVariable Integer id) {
		return ts.getTeacherById(id);
	}
	@PutMapping("/mAndA/{id}")
	public Student marksAndAttendanceUp(@PathVariable Integer id,@RequestBody MarksAndAttendance dto) {
		return ss.marksAndAttendanceUpdate(id, dto.getMarks(),dto.getAttendance());
	}
}
