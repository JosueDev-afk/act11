package com.java.act11.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.time.LocalDateTime;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model, HttpSession session) {
        model.addAttribute("title", "Inicio de la actividad 11 Nicholas Josue Ceballos Lopez");

        // Hora/fecha del servidor
        model.addAttribute("serverTime", LocalDateTime.now());

        // Contador de visitas en sesión
        Integer visits = (Integer) session.getAttribute("homeVisits");
        if (visits == null) visits = 0;
        visits++;
        session.setAttribute("homeVisits", visits);
        model.addAttribute("homeVisits", visits);

        return "index";
    }
}