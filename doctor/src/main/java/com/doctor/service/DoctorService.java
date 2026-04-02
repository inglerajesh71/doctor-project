package com.doctor.service;

import com.doctor.dto.DoctorDTO;
import com.doctor.entity.Doctor;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DoctorService {

     DoctorDTO getDoctorDetailsByUsername(String username);
     void updateDoctorProfile(DoctorDTO doctorDTO);

    String[] findFirstNameAndLastNameByUserId(@Param("userId") Long userId);

    List<Doctor> searchDoctors(String name, String speciality);
}
