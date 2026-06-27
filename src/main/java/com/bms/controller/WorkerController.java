package com.bms.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.bms.entity.User;
import com.bms.entity.Worker;
import com.bms.service.WorkerService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/workers")
public class WorkerController {

    private final WorkerService workerService;

    public WorkerController(WorkerService workerService) {
        this.workerService = workerService;
    }

    @GetMapping("/worker-dashboard")
    public String workerDashboard() {

        return "worker-dashboard";
    }
    @GetMapping("/new")
    public String showForm(Model model) {

        model.addAttribute("worker", new Worker());

        return "worker-form";
    }

    @PostMapping("/save")
    public String saveWorker(Worker worker,
                             HttpSession session) {

        User owner =
                (User) session.getAttribute("loggedInUser");

        worker.setOwner(owner);

        workerService.saveWorker(worker);

        return "redirect:/workers/list";
    }
    
    @GetMapping("/list")
    public String listWorkers(Model model,
                              HttpSession session) {

        User owner =
                (User) session.getAttribute("loggedInUser");

        model.addAttribute(
                "workers",
                workerService.getWorkersByOwner(owner));

        return "worker-list";
    }
    @GetMapping("/delete/{id}")
    public String deleteWorker(@PathVariable Long id) {

        workerService.deleteWorker(id);

        return "redirect:/workers/list";
    }
}