package com.predio.luizdecamoes.controller;

import com.predio.luizdecamoes.entities.Carros;
import com.predio.luizdecamoes.entities.Moradores;
import com.predio.luizdecamoes.service.CarroService;
import com.predio.luizdecamoes.service.MoradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/moradores")
public class MoradorController {

    @Autowired
    private MoradorService moradorService;

    @Autowired
    private CarroService carroService;

    @Autowired
    public MoradorController(MoradorService moradoresService, CarroService carrosService) {
        moradoresService = moradorService;
        carrosService = carroService;
    }

    @GetMapping("/{id}")
    public String findById(Model model,@RequestParam("moradoresId") Long id){
        Moradores morador = moradorService.findById(id);
        model.addAttribute("morador", morador);
        return "moradores/morador-detalhes";
    }

    @GetMapping("/lista")
    public String findAll(Model model) {
        List<Moradores> moradoresList = moradorService.findAll();
        model.addAttribute("moradores", moradoresList);
        return "moradores/lista-moradores";
    }

    @GetMapping("/formulario")
    public String formularioMorador(Model model) {
        Moradores morador = new Moradores();
        model.addAttribute("moradores", morador);
        return "moradores/form-moradores";
    }

    @PostMapping("/adicionar")
    public String addMoradores(@ModelAttribute("moradores") Moradores moradores) {
        moradorService.save(moradores);
        return "redirect:/moradores/lista";
    }

    @GetMapping("/formularioCarro")
    public String formularioCarro(Model model) {
        model.addAttribute("moradores", moradorService.findAll());
        model.addAttribute("carros", carroService.findAll());
    return "moradores/form-adicionar-carro";
    }

    @GetMapping("/carros/{id}")
    @ResponseBody
    public List<Carros> listarCarrosApt(@PathVariable Long id){
        return moradorService.buscarCarroPorApt(id);
    }

    @PostMapping("/adicionarCarro")
    public String addCarro(@RequestParam("idMoradores") Long idMoradores, @RequestParam("idCarros") Long idCarros) {
        moradorService.addCarro(idMoradores, idCarros);
        return "redirect:/moradores/formularioCarro";
    }

    @GetMapping("/formularioEditar")
    public String formularioMoradorEditar(@RequestParam("moradoresId") Long id, Model model) {
        Moradores morador = moradorService.findById(id);
        model.addAttribute("moradores", morador);
        return "moradores/form-moradores";
    }

    @GetMapping("/apagar")
    public String apagar(@RequestParam("moradoresId") Long id) {
        moradorService.deleteById(id);
        return "redirect:/moradores/lista";
    }
}
