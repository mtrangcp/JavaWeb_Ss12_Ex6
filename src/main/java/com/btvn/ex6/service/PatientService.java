package com.btvn.ex6.service;

import com.btvn.ex6.model.entity.Patient;
import com.btvn.ex6.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    @Autowired
    private PatientRepository repository;

    public List<Patient> getList(){
        return repository.getAll();
    }

    public Patient insert(Patient patient){
        return repository.add(patient);
    }

}
