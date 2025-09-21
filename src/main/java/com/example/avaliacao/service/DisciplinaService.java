package com.example.avaliacao.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.avaliacao.model.Disciplina;
import com.example.avaliacao.repository.DisciplinaRepository;
import java.util.List;

@Service
public class DisciplinaService {
    private final DisciplinaRepository repo;

    public DisciplinaService(DisciplinaRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public Disciplina create(Disciplina d) {
        repo.findByCodigo(d.getCodigo()).ifPresent(x -> {
            throw new IllegalArgumentException("Código já cadastrado");
        });
        return repo.save(d);
    }

    public List<Disciplina> listAll() {
        return repo.findAll();
    }

    public Disciplina findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Disciplina não encontrada"));
    }
}

