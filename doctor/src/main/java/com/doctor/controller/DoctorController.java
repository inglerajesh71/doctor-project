package com.doctor.controller;

import com.doctor.dto.DoctorDTO;
import com.doctor.entity.City;
import com.doctor.entity.Country;
import com.doctor.entity.Doctor;
import com.doctor.rest.CityService;
import com.doctor.rest.CountryService;
import com.doctor.service.DoctorService;
import com.doctor.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/doctor")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;
    @Autowired
    private UserService userService;
    @Autowired
    private CityService cityService;
    @GetMapping("/dashboard")
    public String showDashboard(Model model){
        model.addAttribute("doctor",getAuthenticatedUserFullName());
        return "doctor/dashboard";
    }

    @GetMapping("/update-profile")
    public String showUpdateProfileForm(Model model, Principal principal) {
        String username = principal.getName();
        DoctorDTO doctorDTO = doctorService.getDoctorDetailsByUsername(username);
        model.addAttribute("doctorDTO", doctorDTO);
        List<City> cities=cityService.getAllCities();
        model.addAttribute("cities",cities);
        return "doctor/update-profile";
    }

    @PostMapping("/update-profile")
    public String updateProfile(@ModelAttribute("doctorDTO") @Valid DoctorDTO doctorDTO,
                                BindingResult result,
                                Model model) {
        if (result.hasErrors()) {
            return "doctor/update-profile";
        }
        System.out.println(doctorDTO);
        doctorService.updateDoctorProfile(doctorDTO);
        model.addAttribute("success", "Profile updated successfully");
        return "redirect:/doctor/dashboard";
    }

    public String getAuthenticatedUserFullName() {

        String userfullname=null;
        // Get the authenticated user's details
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication.getPrincipal() instanceof UserDetails) {
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String username = userDetails.getUsername();
            String fullName[] = doctorService.findFirstNameAndLastNameByUserId(userService.getUserIdByUsername(username));
            userfullname = fullName[0].replace(',', ' ');
        }
        return userfullname;
    }


    @GetMapping("/search-doctors")
    public String searchDoctors(@RequestParam(value = "name", required = false) String name,
                                @RequestParam(value = "speciality", required = false) String speciality,
                                @RequestParam(value = "city", required = false) String city,
                                Model model) {
        List<Doctor> doctors = doctorService.searchDoctors(name, speciality);
        //List<Doctor> doctors = Arrays.asList(new Doctor("Rajesh", "Cardiology", new City("Hingna")));
        System.out.println(doctors);
        model.addAttribute("doctors", doctors);
        return "patient/dashboard";
    }


    @GetMapping("/appointments-today")
    public String loadTodaysAppointments(Model model) {
        // Add model attributes if needed
        return "doctor/appointments-today";
    }

    @GetMapping("/appointments-all")
    public String loadAllAppointments(Model model) {
        // Add model attributes if needed
        return "appointments-all";
    }

    @GetMapping("/patient-list")
    public String loadPatientList(Model model) {
        // Add model attributes if needed
        return "patient-list";
    }



}
