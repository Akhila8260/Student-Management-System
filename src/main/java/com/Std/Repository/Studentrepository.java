package com.Std.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Std.Entity.Student;

public interface Studentrepository extends JpaRepository<Student, Long> {

}
