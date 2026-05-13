package info.inetsolv.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import info.inetsolv.pojo.Student;
import info.inetsolv.reader.ExcelReader;
import info.inetsolv.repo.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository repository;
	
	public void uploadExcel(MultipartFile file) {
		if(file.isEmpty()) {
			throw new RuntimeException("File is Empty...!");
		}
		List<Student> students = ExcelReader.readExcel(file);
		repository.saveAll(students);
	}
	

}
