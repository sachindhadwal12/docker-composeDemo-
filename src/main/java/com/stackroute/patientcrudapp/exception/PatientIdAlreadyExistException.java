package com.stackroute.patientcrudapp.exception;

public class PatientIdAlreadyExistException extends Exception{
    public PatientIdAlreadyExistException(String message) {
        super(message);
    }
}
