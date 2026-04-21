package com.predio.luizdecamoes.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    @GetMapping("/paginaLogin")
    public String paginaLogin(){
        return "login";
    }
}
