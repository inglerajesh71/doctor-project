package com.doctor.service;

import com.doctor.dto.PatientDTO;
import com.doctor.dto.PatientRequestDTO;
import com.doctor.entity.Patient;

public interface PatientService {
    public void ceatePatientUser(PatientRequestDTO patientRequestDTO);

    String[] findFirstNameAndLastNameByUserId(Long userIdByUsername);
    public PatientDTO getPatientDetailsByUserId(Long userId);
    public void updateContactDetails(PatientDTO patientDto);

    public PatientDTO getPatientDetailsByUsername(String username);

    Patient getLoggedInPatient();
}
