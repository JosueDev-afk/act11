package com.java.act11.controller;

import com.java.act11.model.UserForm;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    @ModelAttribute("userForm")
    public UserForm userForm() {
        return new UserForm();
    }

    // Manejo de formularios: mostrar formulario de registro
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        return "register";
    }

    // Validación de datos + manejo de formulario: procesar envío
    @PostMapping("/register")
    public String processRegister(@Valid @ModelAttribute("userForm") UserForm form,
                                  BindingResult bindingResult,
                                  HttpSession session,
                                  Model model) {
        if (bindingResult.hasErrors()) {
            return "register";
        }
        // Sesión: guardar usuario autenticado/registrado
        session.setAttribute("user", form);
        // Inicializar contador de sesión
        Integer counter = (Integer) session.getAttribute("counter");
        session.setAttribute("counter", counter == null ? 1 : counter);
        return "redirect:/dashboard";
    }

    // Sesión: dashboard que usa datos almacenados en sesión
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        UserForm user = (UserForm) session.getAttribute("user");
        if (user == null) {
            return "redirect:/register";
        }
        Integer counter = (Integer) session.getAttribute("counter");
        model.addAttribute("nombre", user.getNombre());
        model.addAttribute("correo", user.getCorreo());
        model.addAttribute("counter", counter == null ? 0 : counter);
        return "dashboard";
    }

    // Sesión: contador que persiste por sesión
    @PostMapping("/counter/increment")
    public String incrementCounter(HttpSession session) {
        Integer counter = (Integer) session.getAttribute("counter");
        if (counter == null) counter = 0;
        session.setAttribute("counter", counter + 1);
        return "redirect:/dashboard";
    }
}