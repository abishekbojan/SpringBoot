package com.example.app.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.app.student.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> { //long is the primary key that we are using here, the syntax itself is like data and the long

}