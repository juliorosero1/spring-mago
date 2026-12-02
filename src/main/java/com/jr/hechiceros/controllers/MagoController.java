package com.jr.hechiceros.controllers;

import com.jr.hechiceros.models.Mago;
import com.jr.hechiceros.services.MagoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/magos")
public class MagoController {
    private final MagoService magoService;

    public MagoController(MagoService magoService) {
        this.magoService = magoService;
    }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("magos", magoService.traerTodos());
        return "magos/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("mago", new Mago());
        return "magos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(Mago mago){
        magoService.guardar(mago);
        return "magos/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar( @PathVariable int id){
        magoService.eliminar(id);
        return "redirect:/magos";
    }
}
