package com.example.avaliacao.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.avaliacao.model.*;
import com.example.avaliacao.repository.*;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MatriculaService {
    private final MatriculaRepository matRepo;
    private final AlunoRepository alunoRepo;
    private final DisciplinaRepository discRepo;

    public MatriculaService(MatriculaRepository matRepo, AlunoRepository alunoRepo, DisciplinaRepository discRepo) {
        this.matRepo = matRepo;
        this.alunoRepo = alunoRepo;
        this.discRepo = discRepo;
    }

    @Transactional
    public Matricula matricular(Long alunoId, Long disciplinaId) {
        Aluno a = alunoRepo.findById(alunoId).orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado"));
        Disciplina d = discRepo.findById(disciplinaId).orElseThrow(() -> new IllegalArgumentException("Disciplina não encontrada"));
        if (matRepo.findByAlunoIdAndDisciplinaId(alunoId, disciplinaId).isPresent()) {
            throw new IllegalStateException("Aluno já matriculado nessa disciplina");
        }
        Matricula m = new Matricula();
        m.setAluno(a);
        m.setDisciplina(d);
        return matRepo.save(m);
    }

    @Transactional
    public Matricula atribuirNota(Long alunoId, Long disciplinaId, Double nota) {
        Matricula m = matRepo.findByAlunoIdAndDisciplinaId(alunoId, disciplinaId)
                .orElseThrow(() -> new IllegalArgumentException("Matrícula não encontrada"));
        m.setNota(nota);
        return matRepo.save(m);
    }

    public List<Aluno> listarAprovados(Long disciplinaId) {
        return matRepo.findByDisciplinaId(disciplinaId).stream()
                .filter(m -> m.getNota() != null && m.getNota() >= 7.0)
                .map(Matricula::getAluno)
                .collect(Collectors.toList());
    }

    public List<Aluno> listarReprovados(Long disciplinaId) {
        return matRepo.findByDisciplinaId(disciplinaId).stream()
                .filter(m -> m.getNota() != null && m.getNota() < 7.0)
                .map(Matricula::getAluno)
                .collect(Collectors.toList());
    }
}
