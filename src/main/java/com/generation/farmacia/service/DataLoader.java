package com.generation.farmacia.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.generation.farmacia.model.Usuario;
import com.generation.farmacia.repository.UsuarioRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner init(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (usuarioRepository.findByUsuario("admin").isEmpty()) {
                Usuario admin = new Usuario();
                admin.setNome("Admin Root");
                admin.setUsuario("admin@local.com");
                admin.setSenha(passwordEncoder.encode("123456"));
                usuarioRepository.save(admin);
                System.out.println("🛸 Admin criado: usuario=admin, senha=123456");
            }
        };
    }
}
