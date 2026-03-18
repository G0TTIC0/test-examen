package com.evaluacion.gestion.controller;

import com.evaluacion.gestion.dto.RepositorioDTO;
import com.evaluacion.gestion.model.Usuario;
import com.evaluacion.gestion.repository.UsuarioRepository;
import com.evaluacion.gestion.service.GitHubService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/github")
public class GitHubController {

    @Autowired
    private GitHubService gitHubService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/repositorios")
    public ResponseEntity<List<RepositorioDTO>> getRepos(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) return ResponseEntity.status(401).build();

        String githubId = principal.getAttribute("id").toString();

        return usuarioRepository.findByGithubId(githubId)
                .map(user -> ResponseEntity.ok(gitHubService.listarRepositorios(user.getAccessToken())))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/repositorios/{nombre}")
    public ResponseEntity<RepositorioDTO> getRepoPorNombre(
            @AuthenticationPrincipal OAuth2User principal,
            @PathVariable String nombre) {

        if (principal == null) return ResponseEntity.status(401).build();
        String githubId = principal.getAttribute("id").toString();

        return usuarioRepository.findByGithubId(githubId)
                .map(user -> {
                    List<RepositorioDTO> repos = gitHubService.listarRepositorios(user.getAccessToken());
                    return repos.stream()
                            .filter(r -> r.getNombre().equalsIgnoreCase(nombre))
                            .findFirst()
                            .map(ResponseEntity::ok)
                            .orElse(ResponseEntity.notFound().build());
                })
                .orElse(ResponseEntity.notFound().build());
    }
}