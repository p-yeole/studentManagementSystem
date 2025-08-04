package com.studentManagement.Service;

import java.util.List;

import com.studentManagement.Entity.Student;

public interface StudentService {
	List<Student> getAllStudents();

	Student getStudentById(Long id);

	Student getStudentByName(String name);
	
	Student getStudentByEmail(String email);
	
	Student createStudent(Student student);

	Student updateStudent(Student student, Long id);
	
	void deleteStudent(Long id);
}
