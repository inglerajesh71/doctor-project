package com.doctor.service;

import com.doctor.dto.DoctorDTO;
import com.doctor.dto.PatientDTO;
import com.doctor.dto.PatientRequestDTO;
import com.doctor.entity.Doctor;
import com.doctor.entity.Patient;
import com.doctor.entity.Role;
import com.doctor.entity.User;
import com.doctor.exception.ResourceNotFoundException;
import com.doctor.repo.CityRepository;
import com.doctor.repo.PatientRepository;
import com.doctor.repo.RoleRepository;
import com.doctor.repo.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Service
public class PatientServiceImpl implements PatientService{

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CityRepository cityRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private ModelMapper modelMapper;
    public void ceatePatientUser(PatientRequestDTO patientRequestDTO) {

        //Create a user
        User user = new User();
        user.setUsername(patientRequestDTO.getUsername());
        user.setPassword(passwordEncoder.encode(patientRequestDTO.getPassword()));
        user.setEnabled(true);
        user.setEmail(patientRequestDTO.getEmail());

        //Create Patient
        Patient patient=new Patient();
        patient.setFirstName(patientRequestDTO.getFirstName());
        patient.setLastName(patientRequestDTO.getLastName());
        patient.setPhoneNumber(patientRequestDTO.getPhoneNumber());
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
        // Get city and user references
        patient.setCity(cityRepository.findById(Math.toIntExact(patientRequestDTO.getCityId())).orElse(null));
        patient.setPinCode(patientRequestDTO.getPinCode());

        //Establish relation between User and Patient
        user.setPatient(patient);
        patient.setUser(user);

        // Fetch the CUSTOMER role
        Role patientRole = roleRepository.findByName("ROLE_PATIENT")
                .orElseThrow(() -> new RuntimeException("Role not found: PATIENT"));

        Set<Role> roles=new HashSet<Role>();
        // Add the PATIENT role to the roles set
        roles.add(patientRole);

        // Assign roles to the user
        user.setRoles(roles);

        userRepository.save(user);
    }

    @Override
    public String[] findFirstNameAndLastNameByUserId(Long userIdByUsername) {
        return patientRepository.findFirstNameAndLastNameByUserId(userIdByUsername);
    }

    public PatientDTO getPatientDetailsByUserId(Long userId) {
        Patient patient = (Patient) patientRepository.findByUserId(userId).get();
        PatientDTO patientDTO=new PatientDTO();
        patientDTO.setId(patient.getId());
        patientDTO.setAddress(patient.getAddress());
        patientDTO.setPhoneNumber(patient.getPhoneNumber());
        patientDTO.setEmail(userRepository.findById(userId).get().getEmail());
        return patientDTO;
    }

    public void updateContactDetails(PatientDTO patientDto) {
        System.out.println(patientDto.getId()+" "+patientDto.getEmail());
        Patient patient = patientRepository.findById(patientDto.getId()).get();
        System.out.println(patient.getId()+" "+patient.getUser().getEmail());
        patient.setPhoneNumber(patientDto.getPhoneNumber());
        getUserByPatientId(patientDto.getId()).setEmail(patientDto.getEmail());
        patient.setAddress(patientDto.getAddress());
        patientRepository.save(patient);
    }



    @Override
    public PatientDTO getPatientDetailsByUsername(String username) {
        Patient patient = (Patient) patientRepository.findByUserUsername(username).get();
        return modelMapper.map(patient, PatientDTO.class);
    }

    @Override
    public Patient getLoggedInPatient() {
        // Get the username of the currently logged-in user
        String username = null;
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            username = ((UserDetails) principal).getUsername();
        } else {
            username = principal.toString();
        }

        // Assuming Patient has a One-to-One relationship with User
        return (Patient) patientRepository.findByUserUsername(username)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    public User getUserByPatientId(Long patientId) {
        Patient patient = patientRepository.findById(patientId).get();
        return patient.getUser();  // Assuming there's a getUser() method in Patient entity
    }
}
