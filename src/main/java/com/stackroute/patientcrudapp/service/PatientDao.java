package com.stackroute.patientcrudapp.service;

import com.stackroute.patientcrudapp.exception.PatientIdAlreadyExistException;
import com.stackroute.patientcrudapp.exception.PatientIdDoesNotExistException;
import com.stackroute.patientcrudapp.model.Patient;

import java.util.List;

public interface PatientDao {

//    To add the Patient in Db

    public Patient addPatient(Patient patient) throws PatientIdAlreadyExistException;

//    Fetch all the Patients from DB

    public List<Patient> getAllPatients();

//    Delete the patient from DB

    public boolean deletePatientById(int pId) throws PatientIdDoesNotExistException;

//  update Patient in DB

    public Patient updatePatient(Patient patient) throws PatientIdDoesNotExistException;

    public List<Patient> getPatientByName(String name);

    public List<Patient> getPatientByIdLessThan(int id);
}
