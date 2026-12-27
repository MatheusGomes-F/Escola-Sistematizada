package com.example.EscolaSistematizada;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class OlaController {

    @GetMapping("/ola")
    public String ola(Model model) {
        model.addAttribute("mensagem", "Bem-vindo à plataforma de estudos!");
        return "ola";
    }
}