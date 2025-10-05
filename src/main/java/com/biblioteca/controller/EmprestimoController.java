package com.biblioteca.controller;

import com.biblioteca.model.Emprestimo;
import com.biblioteca.model.Livro;
import com.biblioteca.model.Usuario;
import com.biblioteca.service.EmprestimoService;
import com.biblioteca.service.LivroService;
import com.biblioteca.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/emprestimos")
public class EmprestimoController {

    @Autowired
    private EmprestimoService emprestimoService;

    @Autowired
    private LivroService livroService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public String listarEmprestimos(Model model) {
        model.addAttribute("emprestimos", emprestimoService.findAll());
        return "emprestimos/lista";
    }

    @GetMapping("/ativos")
    public String listarEmprestimosAtivos(Model model) {
        model.addAttribute("emprestimos", emprestimoService.findEmprestimosAtivos());
        return "emprestimos/lista";
    }

    @GetMapping("/novo")
    public String mostrarFormularioNovoEmprestimo(Model model) {
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setDataRetirada(LocalDate.now());
        emprestimo.setDataDevolucao(LocalDate.now().plusWeeks(2)); // 2 semanas padrão

        model.addAttribute("emprestimo", emprestimo);
        model.addAttribute("livrosDisponiveis", livroService.findDisponiveis());
        model.addAttribute("usuarios", usuarioService.findAll());

        return "emprestimos/formulario";
    }

    @PostMapping("/salvar")
    public String salvarEmprestimo(@Valid @ModelAttribute Emprestimo emprestimo,
                                   BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("livrosDisponiveis", livroService.findDisponiveis());
            model.addAttribute("usuarios", usuarioService.findAll());
            return "emprestimos/formulario";
        }

        // Validação adicional para data de devolução
        if (emprestimo.getDataDevolucao().isBefore(emprestimo.getDataRetirada())) {
            result.rejectValue("dataDevolucao", "error.emprestimo",
                    "Data de devolução deve ser posterior à data de retirada");
            model.addAttribute("livrosDisponiveis", livroService.findDisponiveis());
            model.addAttribute("usuarios", usuarioService.findAll());
            return "emprestimos/formulario";
        }

        emprestimoService.save(emprestimo);
        return "redirect:/emprestimos/ativos";
    }

    @GetMapping("/devolver/{id}")
    public String devolverLivro(@PathVariable Long id) {
        emprestimoService.devolverLivro(id);
        return "redirect:/emprestimos/ativos";
    }
}