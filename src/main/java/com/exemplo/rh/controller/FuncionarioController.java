package com.exemplo.rh.controller;

import com.exemplo.rh.model.Funcionario;
import com.exemplo.rh.model.Departamento;
import com.exemplo.rh.model.Cargo;
import com.exemplo.rh.service.FuncionarioService;
import com.exemplo.rh.service.DepartamentoService;
import com.exemplo.rh.service.CargoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/funcionarios")
public class FuncionarioController {

    @Autowired
    private FuncionarioService service;
    @Autowired
    private DepartamentoService departamentoService;
    @Autowired
    private CargoService cargoService;

    @GetMapping
    public String listar(Model model,
                         @RequestParam(required=false) Long departamento,
                         @RequestParam(required=false) Long cargo,
                         @RequestParam(required=false) Long chefe,
                         @RequestParam(defaultValue="0") int page) {
        Pageable p = PageRequest.of(page, 10);
        Page<Funcionario> pageResult;
        if (departamento != null) pageResult = service.findByDepartamento(departamento, p);
        else if (cargo != null) pageResult = service.findByCargo(cargo, p);
        else if (chefe != null) pageResult = service.findByChefe(chefe, p);
        else pageResult = service.findAll(p);

        model.addAttribute("funcionariosPage", pageResult);
        model.addAttribute("departamentos", departamentoService.listar());
        model.addAttribute("cargos", cargoService.listar());
        return "funcionarios/list";
    }

    @GetMapping("/novo")
    public String novo(Model model){
        model.addAttribute("funcionario", new Funcionario());
        model.addAttribute("departamentos", departamentoService.listar());
        model.addAttribute("cargos", cargoService.listar());
        return "funcionarios/form";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model){
        service.findById(id).ifPresent(f -> model.addAttribute("funcionario", f));
        model.addAttribute("departamentos", departamentoService.listar());
        model.addAttribute("cargos", cargoService.listar());
        return "funcionarios/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute @Valid Funcionario f, BindingResult br, Model model, RedirectAttributes ra){
        if (br.hasErrors()){
            model.addAttribute("departamentos", departamentoService.listar());
            model.addAttribute("cargos", cargoService.listar());
            return "funcionarios/form";
        }
        try {
            service.salvar(f);
            ra.addFlashAttribute("success", "Funcionário salvo com sucesso.");
            return "redirect:/funcionarios";
        } catch (Exception e){
            model.addAttribute("error", e.getMessage());
            model.addAttribute("departamentos", departamentoService.listar());
            model.addAttribute("cargos", cargoService.listar());
            return "funcionarios/form";
        }
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id, RedirectAttributes ra){
        try {
            service.excluir(id);
            ra.addFlashAttribute("success", "Funcionário excluído.");
        } catch (Exception e){
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/funcionarios";
    }
}
