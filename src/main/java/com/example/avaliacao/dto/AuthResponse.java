package com.example.avaliacao.dto;

public class AuthResponse {

    private String token;

    public AuthResponse() {
        // Construtor vazio necessário para frameworks que usam reflexão (opcional)
    }

    public AuthResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
