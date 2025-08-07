package com.Std.Service.Implementation;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;


import com.Std.Entity.Student;
import com.Std.Repository.Studentrepository;
import com.Std.Service.StudentService;
@Service
public class StudentServiceImp implements StudentService {
	@Autowired
	 private Studentrepository stdrepo;
	
	public StudentServiceImp(Studentrepository stdrepository) {
		super();
		this.stdrepo=stdrepository;
	}
	 
	
	@Override
	public List<Student> getAllStudents() {
		return stdrepo.findAll();
	}


	@Override
	public Student saveStudent(Student student) {
		
		return stdrepo.save(student);
	}


	@Override
	public Student getStudentByid(Long id) {
		return stdrepo.findById(id).get();
	}


	@Override
	public Student updateStudent(Student student) {
		return stdrepo.save(student);
	}


	@Override
	public void deleteStudentById(Long id) {
	stdrepo.deleteById(id);
		
	}


	@Override
	public Page<Student> findPaginated(int pageno, int pageSize) {
	  Pageable pagable= PageRequest.of(pageno -  1, pageSize);
	    return this.stdrepo.findAll(pagable);
	}


	
	

}
