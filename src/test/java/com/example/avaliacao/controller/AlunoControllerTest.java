package com.example.avaliacao.controller;

import com.example.avaliacao.dto.AlunoDTO;
import com.example.avaliacao.model.Aluno;
import com.example.avaliacao.service.AlunoService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = AlunoController.class)
class AlunoControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private AlunoService service;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void postAluno_deveRetornar201() throws Exception {
        AlunoDTO dto = new AlunoDTO();
        dto.setNome("Joao");
        dto.setCpf("11122233344");
        dto.setEmail("j@j.com");
        dto.setTelefone("99999-0000");
        dto.setEndereco("Rua X");

        Aluno saved = new Aluno();
        saved.setId(1L);
        saved.setNome("Joao");

        when(service.create(any())).thenReturn(saved);

        mvc.perform(post("/api/alunos")
                        .contentType("application/json")
                        .content(mapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }
}
