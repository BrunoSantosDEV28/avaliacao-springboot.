package com.example.avaliacao.controller;

import org.springframework.http.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.example.avaliacao.service.AlunoService;
import com.example.avaliacao.model.Aluno;
import com.example.avaliacao.dto.AlunoDTO;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/alunos")
@Validated
public class AlunoController {
    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) { this.alunoService = alunoService; }

    @PostMapping
    public ResponseEntity<Aluno> create(@Valid @RequestBody AlunoDTO dto) {
        Aluno a = new Aluno();
        a.setNome(dto.getNome());
        a.setCpf(dto.getCpf());
        a.setEmail(dto.getEmail());
        a.setTelefone(dto.getTelefone());
        a.setEndereco(dto.getEndereco());
        Aluno saved = alunoService.create(a);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<Aluno> list() {
        return alunoService.listAll();
    }
}
