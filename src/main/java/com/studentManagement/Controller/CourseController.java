package com.studentManagement.Controller;

import java.util.List;
import java.util.Optional;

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

import com.studentManagement.Entity.Course;
import com.studentManagement.Entity.Student;
import com.studentManagement.Service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

	@Autowired
	private CourseService courseService;

	public CourseController() {
		super();
	}

	// get All courses List
	@GetMapping("/")
	public ResponseEntity<List<Course>> getCourses() {
		List<Course> allCourses = courseService.getAllCourses();
		return new ResponseEntity<>(allCourses, HttpStatus.OK);
	}

	// get course by id
	@GetMapping("/id/{id}")
	public ResponseEntity<Course> getCourses(@PathVariable Long id) {
		Course courseById = courseService.getCourseById(id);
		if(courseById==null) return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
		return new ResponseEntity<>(courseById, HttpStatus.OK);
	}

	// get course by name
	@GetMapping("/name/{name}")
	public ResponseEntity<Course> getCourses(@PathVariable String name) {
		Course courseByName = courseService.getCourseByName(name);
		if(courseByName==null) return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
		return new ResponseEntity<>(courseByName, HttpStatus.OK);
	}

	// create Course
	@PostMapping("/")
	public ResponseEntity<String> createCourse(@RequestBody Course course) {
		Course newCourse = courseService.createCourse(course);
		if (newCourse != null)
			return new ResponseEntity<>("Course created successfully", HttpStatus.CREATED);
		return new ResponseEntity<>("Course creation failed", HttpStatus.INTERNAL_SERVER_ERROR);
	}

	// update course details by id & RequestBody
	@PutMapping("/id/{id}")
	public ResponseEntity<String> updateCourseDetails(@RequestBody Course course, @PathVariable Long id) {
		Course updatedCourse = courseService.updateCourse(course, id);
		if (updatedCourse != null)
			return new ResponseEntity<>("Course details updated successfully", HttpStatus.OK);
		return new ResponseEntity<>("Updating Course details failed", HttpStatus.INTERNAL_SERVER_ERROR);

	}

	// delete course by id
	@DeleteMapping("/id/{id}")
	public ResponseEntity<String> deleteCourseById(@PathVariable Long id) {
		Course course = courseService.getCourseById(id);
		if (course == null)
			return new ResponseEntity<>("Course details not found. Please enter correct id.", HttpStatus.NOT_FOUND);
		courseService.deleteCourse(id);
		return new ResponseEntity<>("Course deleted successfully", HttpStatus.OK);
	}
}
