package com.studentManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentManagement.Entity.EnrollmentRequest;
import com.studentManagement.Entity.Student;
import com.studentManagement.Service.EnrollmentService;
import com.studentManagement.Service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

	@Autowired
	private StudentService studentService;
	
	@Autowired
    private EnrollmentService enrollmentService;

	public StudentController() {
		super();
	}

	// getAllStudents
	@GetMapping("/")
	public ResponseEntity<List<Student>> getAllStudents() {

		List<Student> allStudents = studentService.getAllStudents();
		return new ResponseEntity<>(allStudents, HttpStatus.OK);

	}

	// find by id
	@GetMapping("/id/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable Long id) {

		Student existingStudent = studentService.getStudentById(id);
		if (existingStudent != null)
			return new ResponseEntity<>(existingStudent, HttpStatus.OK);
		return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);

	}

	// find by name
	@GetMapping("/name/{name}")
	public ResponseEntity<Student> getStudentByName(@PathVariable String name) {

		Student student = studentService.getStudentByName(name);
		if (student != null)
			return new ResponseEntity<>(student, HttpStatus.OK);
		return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
	}

	// find by email
	@GetMapping("/email/{email}")
	public ResponseEntity<Student> getStudentByEmail(@PathVariable String email) {

		Student student = studentService.getStudentByEmail(email);
		if (student != null)
			return new ResponseEntity<>(student, HttpStatus.OK);
		return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
	}

	// create student
	@PostMapping("/")
	public ResponseEntity<String> createStudent(@RequestBody Student student) {
		Student newStudent = studentService.createStudent(student);
		if (newStudent != null)
			return new ResponseEntity<>("Student registered successfully", HttpStatus.CREATED);
		return new ResponseEntity<>("Student registration failed", HttpStatus.INTERNAL_SERVER_ERROR);
	}

	// modify student
	@PutMapping("/id/{id}")
	public ResponseEntity<String> updateStudentDetails(@RequestBody Student student, @PathVariable Long id) {
		Student updatedStudent = studentService.updateStudent(student, id);
		if (updatedStudent != null)
			return new ResponseEntity<>("Student details updated successfully", HttpStatus.OK);
		return new ResponseEntity<>("Updating Student details failed", HttpStatus.INTERNAL_SERVER_ERROR);
		
	}
	
	//delete student
	@DeleteMapping("/id/{id}")
	public ResponseEntity<String> deleteStudentById(@PathVariable Long id){
		Student student = studentService.getStudentById(id);
		if(student==null) return new ResponseEntity<>("Student details not found. Please enter correct id", HttpStatus.NOT_FOUND);
		studentService.deleteStudent(id);
		return new ResponseEntity<>("Student deleted successfully", HttpStatus.OK);
	}
	


	//enroll Students to a Course
    @PostMapping("/enroll")
    public ResponseEntity<String> enrollStudent(@RequestBody EnrollmentRequest request) {
        enrollmentService.enrollStudent(request.getStudentId(), request.getCourseId());
        return ResponseEntity.ok("Student enrolled successfully");
    }

}
