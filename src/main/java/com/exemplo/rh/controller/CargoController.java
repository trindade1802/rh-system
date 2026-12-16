package com.exemplo.rh.controller;
import com.exemplo.rh.model.Cargo;
import com.exemplo.rh.service.CargoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cargos")
public class CargoController {
    @Autowired
    private CargoService service;

    @GetMapping
    public String listar(Model model){
        model.addAttribute("cargos", service.listar());
        return "cargos/list";
    }
    @GetMapping("/novo")
    public String novo(Model model){
        model.addAttribute("cargo", new Cargo());
        return "cargos/form";
    }
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute @Valid Cargo c, BindingResult br, RedirectAttributes ra){
        if (br.hasErrors()) return "cargos/form";
        service.salvar(c);
        ra.addFlashAttribute("success","Cargo salvo.");
        return "redirect:/cargos";
    }
    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id, RedirectAttributes ra){
        try { service.excluir(id); ra.addFlashAttribute("success","Excluído."); }
        catch (Exception e){ ra.addFlashAttribute("error", e.getMessage()); }
        return "redirect:/cargos";
    }
}
