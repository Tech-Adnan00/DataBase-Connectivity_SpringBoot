package com.test.servicein;

import java.util.List;

import com.test.model.Student;

public interface StudentServiceIn {

	public Student saveData(Student save);
	public List<Student> getAll();
	public Student getById(Integer id);
	public Student update(Integer id,Student newStudent);
	public void delete(Integer id);
	
}
