package com.predio.luizdecamoes.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.predio.luizdecamoes.entities.Carros;
import com.predio.luizdecamoes.service.CarroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/carros")
public class CarroController {

    private ObjectMapper objectMapper;

    @Autowired
    private CarroService carroService;

    @Autowired
    public CarroController(CarroService carrosService, ObjectMapper theObjectMapper) {
        carrosService = carroService;
        objectMapper = theObjectMapper;
    }

    @GetMapping("/lista")
    public String findAll(Model model) {
        List<Carros> carrosList = carroService.findAll();
        model.addAttribute("carros", carrosList);
        return "carros/lista-carros";
    }

    @GetMapping("/formulario")
    public String formularioMorador(Model model) {
        Carros carros = new Carros();
        model.addAttribute("carros", carros);
        return "carros/form-carros";
    }

    @PostMapping("/adicionar")
    public String addMoradores(@ModelAttribute("carros") Carros carros) {
        carroService.save(carros);
        return "redirect:/carros/lista";
    }

    @GetMapping("/formularioEditar")
    public String formularioMoradorEditar(@RequestParam("carrosId") Long id, Model model) {
        Carros carro = carroService.findById(id);
        model.addAttribute("carros", carro);
        return "carros/form-carros";
    }

    @GetMapping("/apagar")
    public String apagar(@RequestParam("carrosId") Long id) {
        carroService.deleteById(id);
        return "redirect:/carros/lista";
    }
}
