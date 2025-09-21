package com.example.avaliacao.repository;

import jakarta.validation.constraints.*;

public class AlunoDTO {
    @NotBlank
    private String nome;
    @NotBlank
    private String cpf;
    @NotBlank @Email
    private String email;
    private String telefone;
    private String endereco;

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
}
