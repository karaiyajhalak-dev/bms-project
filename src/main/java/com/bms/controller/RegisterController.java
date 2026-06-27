package com.bms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.bms.entity.Business;
import com.bms.entity.User;
import com.bms.service.BusinessService;
import com.bms.service.UserService;

@Controller
public class RegisterController {

    @Autowired
    private BusinessService businessService;

    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public String showRegisterPage(Model model) {

        model.addAttribute("business", new Business());

        return "register";
    }

    @PostMapping("/register")
    public String registerBusiness(
            @RequestParam String businessName,
            @RequestParam String ownerName,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam String password) {

        Business business = new Business(
                businessName,
                ownerName,
                email,
                phone
        );

        businessService.saveBusiness(business);

        User user = new User();

        user.setName(ownerName);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole("OWNER");

        userService.save(user);

        return "redirect:/login";
    }
}