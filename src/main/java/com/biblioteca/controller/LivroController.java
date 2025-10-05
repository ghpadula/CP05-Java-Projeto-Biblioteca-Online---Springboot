package com.biblioteca.controller;

import com.biblioteca.model.Livro;
import com.biblioteca.service.LivroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@Controller
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroService livroService;

    @GetMapping
    public String listarLivros(Model model) {
        model.addAttribute("livros", livroService.findAll());
        return "livros/lista";
    }

    @GetMapping("/disponiveis")
    public String listarLivrosDisponiveis(Model model) {
        model.addAttribute("livros", livroService.findDisponiveis());
        return "livros/lista";
    }

    @GetMapping("/novo")
    public String mostrarFormularioNovoLivro(Model model) {
        model.addAttribute("livro", new Livro());
        return "livros/formulario";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditarLivro(@PathVariable Long id, Model model) {
        Optional<Livro> livro = livroService.findById(id);
        if (livro.isPresent()) {
            model.addAttribute("livro", livro.get());
            return "livros/formulario";
        }
        return "redirect:/livros";
    }

    @PostMapping("/salvar")
    public String salvarLivro(@Valid @ModelAttribute Livro livro, BindingResult result) {
        if (result.hasErrors()) {
            return "livros/formulario";
        }
        livroService.save(livro);
        return "redirect:/livros";
    }

    @GetMapping("/excluir/{id}")
    public String excluirLivro(@PathVariable Long id) {
        livroService.deleteById(id);
        return "redirect:/livros";
    }
}