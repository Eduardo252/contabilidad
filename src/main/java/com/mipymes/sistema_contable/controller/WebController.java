package com.mipymes.sistema_contable.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;

import com.mipymes.sistema_contable.model.AsientoContable;
import com.mipymes.sistema_contable.model.MovimientoContable;
import com.mipymes.sistema_contable.repository.AsientoContableRepository;
import com.mipymes.sistema_contable.repository.CuentaContableRepository;

import java.time.LocalDate;

@Controller
public class WebController {
    
    @Autowired
    private AsientoContableRepository asientoRepository;
    
    @Autowired
    private CuentaContableRepository cuentaRepository;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/asientos";
    }

    @GetMapping("/asientos")
    public String listarAsientos(Model model) {
        model.addAttribute("asientos", asientoRepository.findAll());
        return "asientos/lista";
    }

    @GetMapping("/asientos/nuevo")
    public String nuevoAsiento(Model model) {
        model.addAttribute("asiento", new AsientoContable());
        model.addAttribute("cuentas", cuentaRepository.findAll());
        model.addAttribute("movimiento", new MovimientoContable());
        return "asientos/form";
    }

    @PostMapping("/asientos/guardar")
    public String guardarAsiento(@ModelAttribute AsientoContable asiento, RedirectAttributes redirectAttributes) {
        asiento.setFecha(LocalDate.now());
        asientoRepository.save(asiento);
        redirectAttributes.addFlashAttribute("mensaje", "Asiento guardado exitosamente");
        return "redirect:/asientos";
    }
}