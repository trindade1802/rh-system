package com.exemplo.rh.controller;

import com.exemplo.rh.model.Departamento;
import com.exemplo.rh.service.DepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/departamentos")
public class DepartamentoController {
    @Autowired
    private DepartamentoService service;

    @GetMapping
    public String listar(Model model){
        model.addAttribute("departamentos", service.listar());
        return "departamentos/list";
    }
    @GetMapping("/novo")
    public String novo(Model model){
        model.addAttribute("departamento", new Departamento());
        return "departamentos/form";
    }
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute @Valid Departamento d, BindingResult br, RedirectAttributes ra, Model model){
        if (br.hasErrors()) return "departamentos/form";
        service.salvar(d);
        ra.addFlashAttribute("success","Departamento salvo.");
        return "redirect:/departamentos";
    }
    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id, RedirectAttributes ra){
        try { service.excluir(id); ra.addFlashAttribute("success","Excluído."); }
        catch (Exception e){ ra.addFlashAttribute("error", e.getMessage()); }
        return "redirect:/departamentos";
    }
}
