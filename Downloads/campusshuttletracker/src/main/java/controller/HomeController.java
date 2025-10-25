package com.example.campusshuttletracker.controller;

import com.example.campusshuttletracker.service.ShuttleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ShuttleService shuttleService;

    public HomeController(ShuttleService shuttleService) {
        this.shuttleService = shuttleService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("shuttles", shuttleService.getAll());
        model.addAttribute("totalShuttles", shuttleService.getAll().size());
        model.addAttribute("runningShuttles", shuttleService.getAll().stream().filter(s -> "Running".equals(s.getStatus())).count());
        return "index";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("shuttles", shuttleService.getAll());
        model.addAttribute("totalShuttles", shuttleService.getAll().size());
        model.addAttribute("runningShuttles", shuttleService.getAll().stream().filter(s -> "Running".equals(s.getStatus())).count());
        return "dashboard";
    }

    @GetMapping("/routes")
    public String routes(Model model) {
        model.addAttribute("shuttles", shuttleService.getAll());
        return "routes";
    }

    @GetMapping("/schedule")
    public String schedule() {
        return "schedule";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }
}
