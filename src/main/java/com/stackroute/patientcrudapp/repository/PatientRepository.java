package com.stackroute.patientcrudapp.repository;

import com.stackroute.patientcrudapp.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {
//    custom method
     public List<Patient> findByPatientName(String name);
     public List<Patient> findByPatientIdLessThan(int id);
}
