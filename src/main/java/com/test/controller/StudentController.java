package com.test.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.model.Student;
import com.test.servicein.StudentServiceIn;

@RestController
@RequestMapping("/api")
public class StudentController {
    
	@Autowired
	private StudentServiceIn serviceIn;
	
	@PostMapping("/save")
	public ResponseEntity<Student> save(@RequestBody  Student save) {
		Student savestd= serviceIn.saveData(save);
		if (savestd==null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
		 return ResponseEntity.of(Optional.of(savestd));
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Student>> getAll() {
	List<Student> list = serviceIn.getAll();
		if (list.size() <= 0) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.of(Optional.of(list));
	}
	
	
	@GetMapping("/getAll/{id}")
	public ResponseEntity<Student> findById(@PathVariable Integer id) {	
	 Student student = serviceIn.getById(id);
	if (student==null)
	{
	    return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}
		return ResponseEntity.of(Optional.of(student));
	}
	
	
	@PutMapping("/updte/{id}")
	public Student Update(@PathVariable Integer id,@RequestBody Student newstude) {
		return serviceIn.update(id, newstude);
		
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> delete(@PathVariable Integer id) {

	    serviceIn.delete(id);

	    return ResponseEntity
	            .status(HttpStatus.NO_CONTENT)
	            .body("Student deleted successfully");
	}

	
	
	
}
