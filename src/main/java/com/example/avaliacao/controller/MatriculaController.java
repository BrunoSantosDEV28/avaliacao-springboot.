package com.example.avaliacao.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.example.avaliacao.service.MatriculaService;
import com.example.avaliacao.model.Matricula;
import com.example.avaliacao.dto.NotaDTO;
import jakarta.validation.Valid;
import java.util.List;
import com.example.avaliacao.model.Aluno;

@RestController
@RequestMapping("/api/disciplinas")
public class MatriculaController {
    private final MatriculaService service;

    public MatriculaController(MatriculaService service) { this.service = service; }

    @PostMapping("/{discId}/alunos/{alunoId}")
    public ResponseEntity<Matricula> matricular(@PathVariable Long discId, @PathVariable Long alunoId) {
        Matricula m = service.matricular(alunoId, discId);
        return ResponseEntity.status(HttpStatus.CREATED).body(m);
    }

    @PostMapping("/{discId}/alunos/{alunoId}/nota")
    public ResponseEntity<Matricula> atribuirNota(@PathVariable Long discId, @PathVariable Long alunoId,
                                                  @Valid @RequestBody NotaDTO dto) {
        Matricula m = service.atribuirNota(alunoId, discId, dto.getNota());
        return ResponseEntity.ok(m);
    }

    @GetMapping("/{discId}/aprovados")
    public List<Aluno> aprovados(@PathVariable Long discId) {
        return service.listarAprovados(discId);
    }

    @GetMapping("/{discId}/reprovados")
    public List<Aluno> reprovados(@PathVariable Long discId) {
        return service.listarReprovados(discId);
    }
}
