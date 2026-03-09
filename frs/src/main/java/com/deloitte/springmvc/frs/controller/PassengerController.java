package com.deloitte.springmvc.frs.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.deloitte.springmvc.frs.model.Passenger;

@Controller
public class PassengerController {

    @GetMapping("/passenger/new")
    public String showPassengerForm(Model model) {
        model.addAttribute("passenger", new Passenger());
        return "passenger-form"; // /WEB-INF/views/passenger-form.jsp
    }

    @PostMapping("/passenger/save")
    public String savePassenger(@ModelAttribute("passenger") Passenger passenger,
                                Model model) {

        // TEMP: abhi sirf success page. Later PassengerService/DAO.
        model.addAttribute("savedPassenger", passenger);
        return "passenger-success"; // /WEB-INF/views/passenger-success.jsp
    }
}
