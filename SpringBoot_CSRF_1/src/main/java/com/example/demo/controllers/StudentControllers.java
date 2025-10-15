package com.example.demo.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Student;

import jakarta.servlet.http.HttpServletRequest;


@RestController
public class StudentControllers {

	private List<Student> students= new ArrayList<>(List.of(new Student(1,"aaa",101)
			, new Student(2,"bbb",102)));
	
	
	
	@GetMapping("/students")
	public List<Student> getStudents()
	{
		return students;
		
	}
	
	@GetMapping("/getCsrfToken")
	public CsrfToken getCsrfToken(HttpServletRequest request)
	{
		CsrfToken	 attribute = (CsrfToken)request.getAttribute("_csrf");
		
		return attribute;
	}
	
	
	
	
	@PostMapping("/students")
	public Student addstudent(@RequestBody Student student)
	{
		students.add(student);
		return student;
	}

}
