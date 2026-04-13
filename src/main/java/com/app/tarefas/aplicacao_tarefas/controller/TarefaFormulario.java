package com.app.tarefas.aplicacao_tarefas.controller;

import com.app.tarefas.aplicacao_tarefas.model.Tarefa;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;

@Controller
public class TarefaFormulario {

    @GetMapping("/home")
    public ModelAndView home() {
        ModelAndView mv = new ModelAndView("index");
        String titulo1 = "TAREFA";
        String paragrafo1 = "Lista de Tarefas";
        String nome1 = "Pedro";
        ArrayList<String> nomes = new ArrayList<String>();
        nomes.add("Lisa");
        nomes.add("Olival");
        nomes.add("Lara");
        nomes.add("Maria");
        nomes.add("FullStack");

        mv.addObject("titulo", titulo1);
        mv.addObject("paragrafo", paragrafo1);
        mv.addObject("nome", nome1);
        mv.addObject("listaDeNomes", nomes);
        return mv;
    }

    @PostMapping("/formulario")
    public ModelAndView form(String email) {
        ModelAndView mv = new ModelAndView("formulario");
        mv.addObject("email", email);
        System.out.println(email);
        return mv;
    }
}
