package com.example.avaliacao.security;

import com.example.avaliacao.model.Professor;
import com.example.avaliacao.repository.ProfessorRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final ProfessorRepository repo;

    public CustomUserDetailsService(ProfessorRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Professor p = repo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Professor não encontrado"));
        return User.withUsername(p.getUsername())
                .password(p.getPassword())
                .roles(p.getRole().replace("ROLE_", ""))  // ex: ROLE_PROFESSOR -> professor
                .build();
    }
}
