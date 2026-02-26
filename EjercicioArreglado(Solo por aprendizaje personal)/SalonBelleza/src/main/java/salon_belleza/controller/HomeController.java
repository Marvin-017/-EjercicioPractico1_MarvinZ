package salon_belleza.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String inicio() {
        // Devuelve la vista index.html
        return "index";
    }

    @GetMapping("/contacto")
    public String contacto() {
        // Devuelve la vista contacto.html
        return "contacto";
    }
}