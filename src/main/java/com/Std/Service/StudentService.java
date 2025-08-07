package com.Std.Service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.Std.Entity.Student;

public interface StudentService {
	List<Student> getAllStudents();
	Student saveStudent(Student student);
	Student getStudentByid(Long id);
	Student updateStudent(Student student);
	
	void deleteStudentById(Long id);
	
	Page<Student> findPaginated(int pageno, int pageSize);
}
