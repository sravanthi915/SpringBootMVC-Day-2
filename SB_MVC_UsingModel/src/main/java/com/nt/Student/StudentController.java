package com.nt.Student;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class StudentController {

	@GetMapping("/s")
	public String displayStudentDetails(Model model) {
		model.addAttribute("name", "Rahul");
		model.addAttribute("course","Java Full Stack");
		model.addAttribute("city","Hyderabad");
		return "Student";
	}

}
