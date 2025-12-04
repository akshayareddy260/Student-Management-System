package com.sms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sms.dto.StudentTeacherDetails;
import com.sms.entity.Student;
import com.sms.service.Studentservice;

@RestController
@RequestMapping("/student")
public class StudentController {

	@Autowired
	private Studentservice ss;
	
	@GetMapping("/{id}")
	public Student getStudent(@PathVariable Integer id) {
		return ss.getStudentById(id);
	}
	@PutMapping("/update/{id}")
	public Student updateStudent(@PathVariable Integer id , @RequestBody Student s) {
		return ss.updateStudent(id, s);
	}
}
