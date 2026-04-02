package com.doctor.controller;

import com.doctor.dto.PatientRequestDTO;
import com.doctor.dto.UserRequestDTO;
import com.doctor.dto.UserResponseDTO;
import com.doctor.entity.Doctor;
import com.doctor.entity.User;
import com.doctor.rest.CountryService;
import com.doctor.service.PatientService;
import com.doctor.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private CountryService countryService;
    @Autowired
    private PatientService patientService;
    //For Doctor user
    @GetMapping("/signup")
    public String showSignUpForm(@RequestParam("linkText") String linkText,Model model){
        model.addAttribute("userRequestDTO", new UserRequestDTO());
        model.addAttribute("linkedClick",linkText);
        return "signup";
    }
    //For Doctor user
    @PostMapping("signup")
    public String signUp(@ModelAttribute("userRequestDTO") @Valid UserRequestDTO userRequestDTO,@ModelAttribute("linkedClick") String dp, BindingResult result, Model model){
        if(result.hasErrors()){
            return "signup";
        }
        if(userService.existsByUsername(userRequestDTO.getUsername())){
            model.addAttribute("usernameError", "Username already exists");
            return "signup";
        }
        if(dp.equals("Doctor")) {
            //Create a user if doctor
            User user = new User();
            user.setUsername(userRequestDTO.getUsername());
            user.setPassword(passwordEncoder.encode(userRequestDTO.getPassword()));
            user.setEnabled(true);
            user.setEmail(userRequestDTO.getEmail());

            //Create Doctor
            Doctor doctor = new Doctor();

            //Establish relation between User and Doctor
            user.setDoctor(doctor);
            doctor.setUser(user);

            //Saving User
            User createdUser = userService.createUser(user);
        }

        // Prepare success response DTO
        UserResponseDTO userResponseDTO = new UserResponseDTO(userRequestDTO.getUsername(),
                userRequestDTO.getEmail(),
                "User registered successfully");

        model.addAttribute("userResponseDTO", userResponseDTO);
        return "success";

    }
    //Patient registration form
    @GetMapping("/patient/register")
    public String showPatientRegistrationForm(Model model){
        model.addAttribute("patientRequestDTO",new PatientRequestDTO());
        model.addAttribute("countries",countryService.getAllCountries());
        return "patient/register";
    }
    //Patient registration form submit
    @PostMapping("/patient/register")
    public String patatientRegistration(@ModelAttribute("patientRequestDTO") PatientRequestDTO patientRequestDTO, Model model){
        patientService.ceatePatientUser(patientRequestDTO);

        // Prepare success response DTO
        UserResponseDTO userResponseDTO = new UserResponseDTO(patientRequestDTO.getUsername(),
                patientRequestDTO.getEmail(),
                "User registered successfully");

        model.addAttribute("userResponseDTO", userResponseDTO);
        return "success";
    }

}
