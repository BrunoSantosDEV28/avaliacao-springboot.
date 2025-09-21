package com.example.avaliacao.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.example.avaliacao.service.DisciplinaService;
import com.example.avaliacao.model.Disciplina;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/disciplinas")
public class DisciplinaController {
    private final DisciplinaService service;

    public DisciplinaController(DisciplinaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Disciplina> create(@Valid @RequestBody Disciplina disciplina) {
        Disciplina saved = service.create(disciplina);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<Disciplina> list() {
        return service.listAll();
    }
}
