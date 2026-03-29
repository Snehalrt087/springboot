package com.bookapp.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookapp.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
