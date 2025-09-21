package com.example.avaliacao.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.avaliacao.model.Aluno;
import com.example.avaliacao.repository.AlunoRepository;
import java.util.List;

@Service
public class AlunoService {
    private final AlunoRepository alunoRepo;

    public AlunoService(AlunoRepository alunoRepo) {
        this.alunoRepo = alunoRepo;
    }

    @Transactional
    public Aluno create(Aluno aluno) {
        alunoRepo.findByCpf(aluno.getCpf()).ifPresent(a -> {
            throw new IllegalArgumentException("CPF já cadastrado");
        });
        return alunoRepo.save(aluno);
    }

    public List<Aluno> listAll() {
        return alunoRepo.findAll();
    }

    public Aluno findById(Long id) {
        return alunoRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado"));
    }
}
