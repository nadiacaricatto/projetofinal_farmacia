package com.generation.farmacia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.generation.farmacia.model.Usuario;
import com.generation.farmacia.model.UsuarioLogin;
import com.generation.farmacia.service.UsuarioService;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<Usuario>> getAll() {
        return ResponseEntity.ok(usuarioService.getAll());
    }

    // Colocado após paths literais para evitar conflito
    @PostMapping("/cadastrar")
    public ResponseEntity<Usuario> cadastrar(@RequestBody Usuario usuario) {
        return usuarioService.cadastrarUsuario(usuario)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.badRequest().build());
    }

    @PostMapping("/login")
    public ResponseEntity<UsuarioLogin> login(@RequestBody UsuarioLogin usuarioLogin) {
        return usuarioService.autenticarUsuario(java.util.Optional.of(usuarioLogin))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(401).build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> getById(@PathVariable Long id) {
        return usuarioService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Usuario> atualizar(@PathVariable Long id, @RequestBody Usuario usuario, 
                                             @RequestHeader("Authorization") String token) {
        // verifica se o token é válido e pega o id do usuário logado
        Long idLogado = usuarioService.buscarIdPorUsername(usuarioService.pegarUsernameDoToken(token))
                .orElseThrow(() -> new RuntimeException("Usuário não autenticado corretamente"));

        // só permite atualizar se o id do token for igual ao id do body/URL
        if (!idLogado.equals(id) || !id.equals(usuario.getId())) {
            return ResponseEntity.status(401).build();
        }

        return usuarioService.atualizarUsuario(usuario)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.badRequest().build());
    }
}
