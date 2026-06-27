package com.springJsp.Hospital.Management.System;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PatientController {

	@Autowired
	private PatientService patientService;

	// First Page
	@GetMapping("/")
	public String getHomePage() {

		return "home.jsp";
	}

	// Login Page
	@GetMapping("/login-page")
	public String getLoginPage() {

		return "login.jsp";
	}

	// Register Page
	@GetMapping("/register-page")
	public String getRegisterPage() {

		return "register.jsp";
	}

	@GetMapping("/dashboard")
	public String getDashboard() {

		return "dashboard.jsp";
	}

	// Verify Login
	@PostMapping("/verify-login")
	public String checkLogin(String username, String password, Model model) {

		String result = patientService.checkLogin(username, password);

		if (result.equals("SUCCESS")) {

			return "dashboard.jsp";
		}

		if (result.equals("INVALID_PASSWORD")) {

			model.addAttribute("msg", "Invalid Password");

			return "login.jsp";
		}

		model.addAttribute("msg", "Patient not found. Please register first.");

		return "login.jsp";
	}

	// Register Patient
	@PostMapping("/add-patient")
	public String addPatient(@ModelAttribute Patient patient) {

		boolean isAdded = patientService.addPatient(patient);

		if (isAdded) {

			return "login.jsp";
		}

			return "register.jsp";
	}

	// View Patient By Id
//	@GetMapping("/view-patient")
//	public String viewPatient(@RequestParam int PatientId, Model model) {
//
//		Patient patient = patientService.getPatientById(PatientId);
//
//		if (patient == null) {
//
//			model.addAttribute("msg", "Patient Not Found");
//
//			return "dashboard.jsp";
//		}
//
//		model.addAttribute("patient", patient);
//
//		return "patientdetails.jsp";
//	}
	@GetMapping("/view-patient")
	public String viewPatient(@RequestParam("patientId") int patientId,
	                          Model model) {

	    Patient patient = patientService.getPatientById(patientId);

	    if (patient == null) {
	        model.addAttribute("msg", "Patient Not Found");
	        return "dashboard.jsp";
	    }

	    model.addAttribute("patient", patient);

	    return "patientdetails.jsp";
	}
	

	// View All Petient
	@GetMapping("/view-all-patient")
	public String getAllPatient(Model model) {

		List<Patient> allPatient = patientService.getAllPatient();

		model.addAttribute("patientList", allPatient);

		return "allpatient.jsp";
	}
}