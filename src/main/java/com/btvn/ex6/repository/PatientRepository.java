package com.btvn.ex6.repository;

import com.btvn.ex6.model.entity.Patient;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PatientRepository {
    private final List<Patient> patients = new ArrayList<>();

    @PostConstruct
    public void init() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        patients.add(new Patient("BN_001", "Nguyen Van A",
                LocalDate.parse("12/12/2012", formatter), "0987654321",
                "Ha Noi", "Dau dau", LocalDate.parse("20/12/2012", formatter)));
        patients.add(new Patient("BN_002", "Nguyen Van B",
                LocalDate.parse("12/12/2012", formatter), "0987654321",
                "Ha Noi", "Sổ mũi ", LocalDate.parse("20/12/2012", formatter)));
        patients.add(new Patient("BN_003", "Trần Thị Lan",
                LocalDate.parse("12/12/2012", formatter), "0987654321",
                "Ha Noi", "Chóng mặt", LocalDate.parse("20/12/2012", formatter)));
        patients.add(new Patient("BN_004", "Pham Van C",
                LocalDate.parse("12/12/2012", formatter), "0987654321",
                "Ha Noi", "Đau bụng", LocalDate.parse("20/12/2012", formatter)));


    }

    public List<Patient> getAll() {
        return patients;
    }

    public Patient add(Patient patient) {
        patients.add(patient);
        return patient;
    }


}
