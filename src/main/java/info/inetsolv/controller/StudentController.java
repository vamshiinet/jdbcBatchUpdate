package info.inetsolv.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import info.inetsolv.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

	@Autowired
	private StudentService service;
	
	@PostMapping("/upload")
	public String upload(@RequestParam("file") MultipartFile file) {
		service.uploadExcel(file);
		return "Excel uploaed and data inserted successfully...!";
	}
	
}
