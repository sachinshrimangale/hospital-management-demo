package com.springJsp.Hospital.Management.System;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PatientService {

    @Autowired
    PatientDao patientDao;

    public boolean addPatient(Patient patient) {

        Patient save = patientDao.save(patient);

        if (save != null) {

            System.err.println("patient added successfully.....");

            return true;
        }
        else {

            return false;
        }
    }
    
    
    public String checkLogin(String un, String ps) {

        List<Patient> allPatient = patientDao.findAll();

        for (Patient patient : allPatient) {

            if (patient.getUsername().equals(un)) {

                if (patient.getPassword().equals(ps)) {

                    return "SUCCESS";
                }
                else {

                    return "INVALID_PASSWORD";
                }
            }
        }

        return "REGISTER_FIRST";
    }
    
    public Patient getPatientById(int id) {

        Patient patient = patientDao.findById(id).orElse(null);

        return patient;
    }

    public List<Patient> getAllPatient() {

        List<Patient> allPatient = patientDao.findAll();

        return allPatient;
    }


	
}