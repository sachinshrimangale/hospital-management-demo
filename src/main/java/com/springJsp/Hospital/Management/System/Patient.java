package com.springJsp.Hospital.Management.System;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@Component
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int PatientId;

    String name;
    int age;
    String email;
    String department;
    double Mobile;
    String disease;

    String username;
    String password;

    public Patient() {

    }

    public Patient(String name, int age, String email,
            String department,
            String mobile, String username,
            String password) {

        this.name = name;
        this.age = age;
        this.email = email;
        this.department = department;
        this.username = username;
        this.password = password;
        this.disease=disease;
    }

	public int getPatientId() {
		return PatientId;
	}

	public void setPatientId(int patientId) {
		PatientId = patientId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public double getMobile() {
		return Mobile;
	}

	public void setMobile(int Mobile) {
		this.Mobile =Mobile;
	}

	public String getDisease() {
		return disease;
	}

	public void setDisease(String disease) {
		this.disease = disease;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "Patient [PatientId=" + PatientId + ", name=" + name + ", age=" + age + ", email=" + email
				+ ", department=" + department + ", Mobile=" + Mobile + ", disease=" + disease + ", username="
				+ username + ", password=" + password + ", getPatientId()=" + getPatientId() + ", getName()="
				+ getName() + ", getAge()=" + getAge() + ", getEmail()=" + getEmail() + ", getDepartment()="
				+ getDepartment() + ", getSalary()=" + getMobile() + ", getDisease()=" + getDisease()
				+ ", getUsername()=" + getUsername() + ", getPassword()=" + getPassword() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}

 
    
    
    
}