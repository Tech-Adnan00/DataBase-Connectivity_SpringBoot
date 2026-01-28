package com.test.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.model.Student;
import com.test.repository.StudentRepository;
import com.test.servicein.StudentServiceIn;

@Service
public class StudentService implements StudentServiceIn {
	
	@Autowired
private StudentRepository repo;	

	@Override
	public Student saveData(Student save) {
		// TODO Auto-generated method stub
		return repo.save(save);
	}

	@Override
	public List<Student> getAll() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Student getById(Integer id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElseThrow(()-> new RuntimeException("Id Not Found"));
	}

	@Override
	public Student update(Integer id, Student newStudent) {
		// TODO Auto-generated method stub
		 Optional<Student> byId = repo.findById(id);
		 if (byId.isPresent()) {
			Student student = byId.get();
			student.setName(newStudent.getName());
			student.setCity(newStudent.getCity());
			student.setEmail(newStudent.getEmail());
			
			return repo.save(student);
		}
		 throw new RuntimeException("Id is Empty");
	}

	@Override
	public void delete(Integer id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
	}

}
