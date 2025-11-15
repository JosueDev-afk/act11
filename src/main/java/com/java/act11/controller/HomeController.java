package com.java.act11.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Inicio de la actividad 11 Nicholas Josue Ceballos Lopez");
        return "index";
    }
}