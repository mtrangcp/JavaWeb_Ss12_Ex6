package com.btvn.ex6.controller;

import com.btvn.ex6.model.entity.Patient;
import com.btvn.ex6.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping({"/", "/patients"})
public class PatientController {
    @Autowired
    private PatientService service;

    @GetMapping
    public String showList(Model model){
        model.addAttribute("list", service.getList());
        return "patients";
    }

    @GetMapping("/add")
    public String showAdd(Model model){
        model.addAttribute("patient", new Patient());
        return "addPatient";
    }

    @PostMapping("/save")
    public String addPatient(@Valid @ModelAttribute("patient") Patient patient,
                             BindingResult bindingResult,Model model){
        if (bindingResult.hasErrors()){
            model.addAttribute("patient", patient);
            return "addPatient";
        }

        service.insert(patient);
        return "redirect:/patients";
    }


}
