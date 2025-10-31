package com.StudentsManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.StudentsManagementSystem.entity.Student;
import com.StudentsManagementSystem.service.StudentService;

import org.springframework.ui.Model;

@org.springframework.stereotype.Controller
class Controller {
	
	@Autowired 
	private StudentService service;
	
	@GetMapping("/home")
	public String home() {
		return "home"; //view page html file-> home.html
	}
	@GetMapping("/students")
	public String getAllStudents(Model model) {
		model.addAttribute("students",service.getAllStudents());
		return "students"; //view
	}
	
	@GetMapping("/students/new")
	public String createStudentForm(Model model) {
		Student student = new Student();//to hold the student object
		model.addAttribute("student",student);
		return "create-student";
	}
	
	   @PostMapping("/students")
	    public String saveStudent(@ModelAttribute("student") Student student,RedirectAttributes redirectAttributes) {
	        service.saveStudent(student);
	        redirectAttributes.addFlashAttribute("message", "✅ Student added successfully!");
	        return "redirect:/students";
	    }
	
	@GetMapping("/students/edit/{id}")
	public String editStudentForm(@PathVariable int id, Model model) {
		model.addAttribute("student",service.getById(id));
		return "edit_student";
	}
	@PostMapping("/students/edit/{id}")
	public String updateStudent(@PathVariable int id, @ModelAttribute Student student, RedirectAttributes redirectAttributes) {
		Student existingStudent = service.getById(id);
		existingStudent.setFirstName(student.getFirstName());
		existingStudent.setLastName(student.getLastName());
		existingStudent.setEmail(student.getEmail());
		
		service.saveStudent(existingStudent);
		redirectAttributes.addFlashAttribute("message", "✅ Student updated successfully!");

		return "redirect:/students";
		
	}
	   @GetMapping("/students/{id}")
	    public String deleteStudent(@PathVariable int id, RedirectAttributes redirectAttributes) {
	        service.deleteById(id);
	        redirectAttributes.addFlashAttribute("message", "🗑️ Student deleted successfully!");
	        return "redirect:/students";
	    }
	   @GetMapping("/about")
	   public String about() {
		   return "about";
	   }

}

























