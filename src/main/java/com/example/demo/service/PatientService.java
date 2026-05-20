package com.example.demo.service;

import com.example.demo.model.Patient;

import java.util.List;
import java.util.Optional;

public interface PatientService {

    Patient create(Patient patient);

    List<Patient> findAll();

    Optional<Patient> findById(Long id);

    Patient update(Long id, Patient patient);

    void deleteById(Long id);

}
