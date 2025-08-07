package com.Std;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.Std.Entity.Student;
import com.Std.Repository.Studentrepository;

@SpringBootApplication
public class StudentManagementSystemApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(StudentManagementSystemApplication.class, args);
	}
	@Autowired
	private Studentrepository studentrepo;
	@Override
	public void run(String... args) throws Exception {
//			Student student1=new Student("Akhil","M.Sahoo", "akm@gmail.com");
//			studentrepo.save(student1);
//			
//			Student student2=new Student("Sm", "aj", "smaj@gmail.com");
//			studentrepo.save(student2);
//			Student student3=new Student("papun", "new"," p@gmail.com");
//			studentrepo.save(student3);
	}
			
			

}
