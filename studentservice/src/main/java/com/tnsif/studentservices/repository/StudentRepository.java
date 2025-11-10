package com.tnsif.studentservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.studentservices.entities.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}

