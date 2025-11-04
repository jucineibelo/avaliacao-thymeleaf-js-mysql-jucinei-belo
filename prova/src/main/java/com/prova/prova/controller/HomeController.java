package com.prova.prova.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/listar-pessoas")
    public String listarPessoas() {
        return "listar-pessoas"; // templates/listar-pessoas.html
    }
}
