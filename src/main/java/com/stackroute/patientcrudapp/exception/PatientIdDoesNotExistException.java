package com.stackroute.patientcrudapp.exception;

public class PatientIdDoesNotExistException extends Exception{
    public PatientIdDoesNotExistException(String message) {
        super(message);
    }
}
