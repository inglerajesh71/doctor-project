package com.doctor.service;
import com.doctor.dto.DoctorDTO;
import com.doctor.entity.City;
import com.doctor.entity.Doctor;
import com.doctor.repo.CityRepository;
import com.doctor.repo.DoctorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorServiceImpl implements DoctorService{
    @Autowired
    private DoctorRepository doctorRepository;
    @Autowired
    private CityRepository cityRepository;
    @Autowired
    private ModelMapper modelMapper;

    public DoctorDTO getDoctorDetailsByUsername(String username) {
        Doctor doctor = doctorRepository.findByUserUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Doctor not found"));
        return modelMapper.map(doctor, DoctorDTO.class);
    }

    public void updateDoctorProfile(DoctorDTO doctorDTO) {
        Doctor doctor = doctorRepository.findById(doctorDTO.getId())
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found"));

        City city = cityRepository.findById(Math.toIntExact(doctorDTO.getCityId()))
                .orElseThrow(() -> new EntityNotFoundException("City not found"));


        // Set the city to the doctor entity
        doctor.setCity(city);

        modelMapper.map(doctorDTO, doctor);
        doctorRepository.save(doctor);
    }

    public String[] findFirstNameAndLastNameByUserId(Long userId) {
        return doctorRepository.findFirstNameAndLastNameByUserId(userId);
    }

    public List<Doctor> searchDoctors(String name, String speciality) {
        return doctorRepository.findByNameOrSpeciality(name, speciality);
    }

}
