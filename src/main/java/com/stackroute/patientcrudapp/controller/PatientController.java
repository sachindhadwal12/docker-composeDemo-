package com.stackroute.patientcrudapp.controller;

import com.stackroute.patientcrudapp.exception.PatientIdAlreadyExistException;
import com.stackroute.patientcrudapp.exception.PatientIdDoesNotExistException;
import com.stackroute.patientcrudapp.model.Patient;
import com.stackroute.patientcrudapp.service.PatientServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1")
public class PatientController {

    @Autowired
    PatientServiceImpl service;


    @PostMapping("addPatient")
    public ResponseEntity<?> savePatient(@RequestBody Patient patient){
        try{
            Patient patient1 = service.addPatient(patient);
            return new ResponseEntity<>(patient1, HttpStatus.CREATED);
        }
        catch (PatientIdAlreadyExistException ex){
            return new ResponseEntity<>(ex.getMessage(),HttpStatus.CONFLICT);
        }
    }

    @GetMapping("getAllPatients")
    public ResponseEntity<?> getAllPatients(){
        return new ResponseEntity<>(service.getAllPatients(),HttpStatus.OK);
    }

   @DeleteMapping("deletePatient/{pId}")
    public ResponseEntity<?> deletePatient(@PathVariable int pId){
      try{
          boolean result = service.deletePatientById(pId);
          return new ResponseEntity<>("Patient Deleted Successfully", HttpStatus.OK);

      }catch (PatientIdDoesNotExistException ex){
          return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
      }

    }

    @PutMapping("updatePatient")
    public ResponseEntity<?> updatePatient(@RequestBody Patient patient) {
        try{
            Patient patient1 = service.updatePatient(patient);
            return new ResponseEntity<>(patient1, HttpStatus.OK);
        }catch (PatientIdDoesNotExistException ex){
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("getPatientByName/{name}")
    public ResponseEntity<?> getPatientByName(@PathVariable String name){
        return new ResponseEntity<>(service.getPatientByName(name), HttpStatus.OK);
    }

    @GetMapping("getPatientByIdLessThan/{id}")
    public ResponseEntity<?> getPatientByIdLessThan(@PathVariable int id){
        return new ResponseEntity<>(service.getPatientByIdLessThan(id), HttpStatus.OK);
    }


}
