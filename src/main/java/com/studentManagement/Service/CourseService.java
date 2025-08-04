package com.studentManagement.Service;

import java.util.List;
import java.util.Optional;

import com.studentManagement.Entity.Course;

public interface CourseService {

	List<Course> getAllCourses();

	Course getCourseById(Long id);

	Course getCourseByName(String name);

	Course createCourse(Course course);

	Course updateCourse(Course course, Long id);

	void deleteCourse(Long id);

}
