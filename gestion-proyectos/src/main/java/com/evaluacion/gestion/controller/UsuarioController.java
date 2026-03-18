package com.evaluacion.gestion.controller;

import com.evaluacion.gestion.dto.UsuarioDTO;
import com.evaluacion.gestion.model.Usuario;
import com.evaluacion.gestion.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repository;

    @GetMapping("/login")
    public String login() {
        return "Login exitoso. Usuario autenticado mediante OAuth2 con GitHub.";
    }

    @GetMapping("/usuario/perfil")
    public UsuarioDTO getPerfil(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) {
            return null;
        }

        return new UsuarioDTO(
                principal.getAttribute("login") != null ? principal.getAttribute("login").toString() : "",
                principal.getAttribute("email") != null ? principal.getAttribute("email").toString() : null,
                principal.getAttribute("avatar_url") != null ? principal.getAttribute("avatar_url").toString() : "",
                "GITHUB"
        );
    }

    @GetMapping("/usuario/lista")
    public List<Usuario> listarTodos() {
        return repository.findAll();
    }
}