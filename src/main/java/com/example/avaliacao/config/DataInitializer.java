package com.example.avaliacao.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.avaliacao.repository.ProfessorRepository;
import com.example.avaliacao.model.Professor;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner init(ProfessorRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.findByUsername("prof").isEmpty()) {
                Professor p = new Professor();
                p.setUsername("prof");
                p.setPassword(encoder.encode("prof123"));
                p.setRole("ROLE_PROFESSOR");
                repo.save(p);
                System.out.println("Usuário seed criado -> username: prof, senha: prof123");
            }
        };
    }
}
