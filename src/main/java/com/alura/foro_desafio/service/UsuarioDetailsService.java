package com.alura.foro_desafio.service;

import com.alura.foro_desafio.domain.usuario.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioDetailsService implements UserDetailsService {
    private final UsuarioRepository repository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        var userDetails = repository.findByEmail(email);

        if (userDetails == null) {
            throw new UsernameNotFoundException("Usuario no encontrado con email: " + email);
        }

        return userDetails;
    }
}
