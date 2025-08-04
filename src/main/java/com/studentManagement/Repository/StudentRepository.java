package com.studentManagement.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentManagement.Entity.Student;

public interface StudentRepository extends JpaRepository<Student,Long>{

	Optional<Student> findByName(String name);
	
	Optional<Student> findByEmail(String email);

}
