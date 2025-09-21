package com.example.avaliacao.service;

import org.junit.jupiter.api.Test;
import org.mockito.*;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import com.example.avaliacao.repository.AlunoRepository;
import com.example.avaliacao.model.Aluno;
import java.util.Optional;

class AlunoServiceTest {

    @Mock
    private AlunoRepository repo;

    @InjectMocks
    private AlunoService service;

    public AlunoServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void criaAluno_quandoCpfNaoExiste_deveSalvar() {
        Aluno a = new Aluno();
        a.setCpf("11122233344");
        a.setNome("Teste");
        a.setEmail("t@t.com");
        when(repo.findByCpf("11122233344")).thenReturn(Optional.empty());
        when(repo.save(any())).thenAnswer(inv -> {
            Aluno arg = inv.getArgument(0);
            arg.setId(1L);
            return arg;
        });

        Aluno saved = service.create(a);
        assertNotNull(saved.getId());
        verify(repo).save(any());
    }

    @Test
    void criaAluno_quandoCpfExiste_lancaErro() {
        Aluno a = new Aluno();
        a.setCpf("111");
        when(repo.findByCpf("111")).thenReturn(Optional.of(new Aluno()));
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.create(a));
        assertTrue(ex.getMessage().contains("CPF"));
    }
}
