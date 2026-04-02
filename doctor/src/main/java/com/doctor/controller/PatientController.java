package com.doctor.controller;

import com.doctor.dto.DoctorDTO;
import com.doctor.dto.PatientDTO;
import com.doctor.entity.City;
import com.doctor.entity.Patient;
import com.doctor.entity.User;
import com.doctor.rest.CityService;
import com.doctor.service.PatientService;
import com.doctor.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/patient")
public class PatientController {
    @Autowired
    private PatientService patientService;
    @Autowired
    private UserService userService;
    @Autowired
    private CityService cityService;
    @GetMapping("/dashboard")
    public String showDashboard(Model model){
        model.addAttribute("patientFullName",getAuthenticatedUserFullName());
        // Get the authenticated user's details
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username=null;
        if (authentication.getPrincipal() instanceof UserDetails) {
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            username = userDetails.getUsername();
        }
        System.out.println(username);
        PatientDTO patientDto = patientService.getPatientDetailsByUserId(userService.getUserIdByUsername(username));
        System.out.println(patientDto.getEmail());
        model.addAttribute("patient", patientDto);
        return "patient/dashboard";
    }

    @PostMapping("/update-contact-details")
    public String updateContactDetails(@ModelAttribute("patient") PatientDTO patientDto, RedirectAttributes redirectAttributes) {
        patientService.updateContactDetails(patientDto);
        redirectAttributes.addFlashAttribute("successMessage","Contact Details updated successfully!");
        //model.addAttribute("success", "Contact details updated successfully!");
        return "redirect:/patient/dashboard";
    }


    public String getAuthenticatedUserFullName() {

        String userfullname=null;
        // Get the authenticated user's details
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication.getPrincipal() instanceof UserDetails) {
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String username = userDetails.getUsername();
            String fullName[] = patientService.findFirstNameAndLastNameByUserId(userService.getUserIdByUsername(username));
            userfullname = fullName[0].replace(',', ' ');
        }
        return userfullname;
    }



}
