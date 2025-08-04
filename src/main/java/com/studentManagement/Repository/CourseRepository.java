package com.studentManagement.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentManagement.Entity.Course;
import com.studentManagement.Entity.Student;

public interface CourseRepository extends JpaRepository<Course,Long>{
	Optional<Course> findByName(String name);
}
