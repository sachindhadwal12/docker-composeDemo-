package com.stackroute.patientcrudapp.service;

import com.stackroute.patientcrudapp.exception.PatientIdAlreadyExistException;
import com.stackroute.patientcrudapp.exception.PatientIdDoesNotExistException;
import com.stackroute.patientcrudapp.model.Patient;
import com.stackroute.patientcrudapp.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientServiceImpl implements PatientDao {

    @Autowired
    PatientRepository repository;

    @Override
    public Patient addPatient(Patient patient) throws PatientIdAlreadyExistException {
        Patient patient1;
        Optional<Patient> optionalPatient = repository.findById(patient.getPatientId());
        if(optionalPatient.isPresent()){
            throw new PatientIdAlreadyExistException("Patient With Same Id Already exist in DB !!");
        }
        else
         patient1 = repository.save(patient);
         return patient1;
    }

    @Override
    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    @Override
    public boolean deletePatientById(int pId) throws PatientIdDoesNotExistException {
        Optional<Patient> optionalPatient = repository.findById(pId);
        if(optionalPatient.isPresent()){
            repository.deleteById(pId);
            return true;
        }
        else
            throw new PatientIdDoesNotExistException("Patient With Given Id Does not exist in DB !!");
    }

    @Override
    public Patient updatePatient(Patient patient) throws PatientIdDoesNotExistException {
        Optional<Patient> optionalPatient = repository.findById(patient.getPatientId());
        if(optionalPatient.isPresent()){
            Patient patient1 = repository.save(patient);
            return patient1;
        }
        else {
            throw new PatientIdDoesNotExistException("Patient With Given Id Does not exist in DB !!");
        }
    }

    @Override
    public List<Patient> getPatientByName(String name) {
        return repository.findByPatientName(name);
    }

    @Override
    public List<Patient> getPatientByIdLessThan(int id) {
        return repository.findByPatientIdLessThan(id);
    }
}
