package com.studentManagement.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentManagement.Entity.Course;
import com.studentManagement.Entity.Student;
import com.studentManagement.Repository.CourseRepository;
import com.studentManagement.Service.CourseService;

import jakarta.transaction.Transactional;

@Service
public class CourseServiceImpl implements CourseService{
	
	public CourseServiceImpl() {
		super();
	}

	@Autowired
	private CourseRepository courseRepository;

	@Override
	public List<Course> getAllCourses() {
		Optional<List<Course>> allCourses = Optional.of(this.courseRepository.findAll());
		if(allCourses.isEmpty()) return null;
		return allCourses.get();
	}

	@Override
	public Course getCourseById(Long id) {
		Optional<Course> courseById = this.courseRepository.findById(id);
		if(courseById.isEmpty()) return null;
		return courseById.get();
	}

	@Override
	public Course getCourseByName(String name) {
		Optional<Course> courseByName = this.courseRepository.findByName(name);
		if(courseByName.isEmpty()) return null;
		return courseByName.get();
	}

	@Override
	@Transactional
	public Course createCourse(Course course) {
		Course newCourse = courseRepository.save(course);
		return newCourse;
	}

	@Override
	@Transactional
	public Course updateCourse(Course course, Long id) {
		Course oldCourse = this.getCourseById(id);
		oldCourse.setName(course.getName());
		oldCourse.setDescription(course.getDescription());
		oldCourse.setDurationInHours(course.getDurationInHours());
		oldCourse.setInstructor(course.getInstructor());
		oldCourse.setPrice(course.getPrice());
		return courseRepository.save(oldCourse);
	}

	@Override
	@Transactional
	public void deleteCourse(Long id) {
		this.courseRepository.deleteById(id);
		
	}
	
	

}
