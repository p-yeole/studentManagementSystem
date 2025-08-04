package com.studentManagement.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentManagement.Entity.Student;
import com.studentManagement.Repository.StudentRepository;
import com.studentManagement.Service.StudentService;

import jakarta.transaction.Transactional;

@Service
public class StudentServiceImpl implements StudentService {

	public StudentServiceImpl() {
		super();
	}

	@Autowired
	private StudentRepository studentRepository;

	@Override
	public List<Student> getAllStudents() {
		Optional<List<Student>> allStudents = Optional.of(studentRepository.findAll());
		if(allStudents.isPresent()) return allStudents.get();
		return null;
	}

	@Override
	public Student getStudentById(Long id) {
		Optional<Student> student = studentRepository.findById(id);
		if(student.isEmpty()) return null;
		return student.get();
	}

	@Override
	public Student getStudentByName(String name) {
		Optional<Student> student = studentRepository.findByName(name);
		if(student.isEmpty()) return null;
		return student.get();
	}

	@Override
	public Student getStudentByEmail(String email) {
		Optional<Student> student = studentRepository.findByEmail(email);
		if(student.isEmpty()) return null;
		return student.get();
	}
	
	@Override
	@Transactional
	public Student createStudent(Student student) {
		Student newStudent = studentRepository.save(student);
		return newStudent;
	}

	@Override
	@Transactional
	public Student updateStudent(Student student, Long id) {
		Student oldStudent = this.getStudentById(id);
		oldStudent.setName(student.getName());
		oldStudent.setEmail(student.getEmail());
		oldStudent.setDob(student.getDob());
		oldStudent.setCourses(student.getCourses());
		return studentRepository.save(oldStudent);
	}

	@Override
	public void deleteStudent(Long id) {
		this.studentRepository.deleteById(id);
		
	}

	

	

}
