package com.Std.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.Std.Entity.Student;
import com.Std.Service.StudentService;

//@RestController
@Controller
public class StudentController {
	@Autowired
	private StudentService studentservice;

// handeler method to handel list students and return mode and view 
	@GetMapping("/students")
	public String listofStudent(Model model) {
		model.addAttribute("students", studentservice.getAllStudents());
		return "students";

	}

	@GetMapping("/students/new")
	public String createStudentForm(Model model) {
//		create student object to hold student form data
		Student student = new Student();
		model.addAttribute("student", student);
		return "create_Student";

	}

	@PostMapping("/students")
	public String saveStudent(@ModelAttribute("student") Student student) {
		studentservice.saveStudent(student);
		return "redirect:/students";
	}

	@GetMapping("/students/edit/{id}")
	public String editStudentForm(@PathVariable Long id, Model model) {
		model.addAttribute("student", studentservice.getStudentByid(id));
		return "edit_Student";
	}

	@PostMapping("/students/{id}")
	public String updateStudent(@PathVariable Long id, 
			@ModelAttribute("student") Student student, Model model) {
//		 get Student from databse by id
		Student existingstudent = studentservice.getStudentByid(id);
		existingstudent.setFirstName(student.getFirstName());
		existingstudent.setLastName(student.getLastName());
		existingstudent.setEmail(student.getEmail());
		//		for save updated student1
		
		studentservice.updateStudent(existingstudent);
		return"redirect:/students";
	}
//  handeler method to handel delete student request
	@GetMapping("/students/{id}")
	public String deleteStudent(@PathVariable Long id) {
		studentservice.deleteStudentById(id);
		return"redirect:/students";
	}
	@GetMapping("/students/page/{pageNo}")
	public String findPaginated(@PathVariable int pageNo, Model model) {
	    int pageSize = 5;
	    Page<Student> page = studentservice.findPaginated(pageNo, pageSize);
	    List<Student> listStudents = page.getContent();

	    model.addAttribute("currentPage", pageNo);
	    model.addAttribute("totalPages", page.getTotalPages());
	    model.addAttribute("totalItems", page.getTotalElements());
	    model.addAttribute("listStudents", listStudents);

	    return "students"; // your Thymeleaf or JSP view
	}


}
