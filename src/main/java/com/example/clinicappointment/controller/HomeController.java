package com.example.clinicappointment.controller;

import com.example.clinicappointment.entity.Doctor;
import com.example.clinicappointment.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping({"/", "/home"})
    public String home(@RequestParam(defaultValue = "") String keyword,
                       @RequestParam(defaultValue = "0") int page,
                       Model model) {
        Page<Doctor> doctorPage = doctorService.getDoctors(keyword, page);
        model.addAttribute("doctorPage", doctorPage);
        model.addAttribute("keyword", keyword);
        return "home";
    }
}