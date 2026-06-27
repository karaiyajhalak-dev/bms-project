package com.bms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bms.entity.User;
import com.bms.entity.Worker;
import com.bms.service.UserService;
import com.bms.service.WorkerService;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;
    @Autowired
    private WorkerService workerService;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        Model model,
                        HttpSession session) {

        User user = userService.login(email, password);

        if (user != null) {
        	session.setAttribute("loggedInUser", user);
            return "redirect:/dashboard";
        }

        // Check Worker table
        Worker worker = workerService.login(email, password);

        if (worker != null) {
        	session.setAttribute("loggedInWorker", worker);
        	
        	System.out.println("Worker Login Success");
            System.out.println("Worker Email: " + worker.getEmail());
            System.out.println("Worker Owner: " + worker.getOwner());
            
            return "redirect:/workers/worker-dashboard";
        }

        model.addAttribute(
                "error",
                "Invalid Email or Password");

        return "login";
    }
}