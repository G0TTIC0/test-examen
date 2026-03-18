package com.evaluacion.gestion.service;

import com.evaluacion.gestion.dto.RepositorioDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.List;
import java.util.Map;
import java.util.Collections;

@Service
public class GitHubService {

    private final WebClient webClient;

    public GitHubService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("https://api.github.com").build();
    }

    public List<RepositorioDTO> listarRepositorios(String token) {
        try {
            return webClient.get()
                    .uri("/user/repos")
                    .headers(h -> h.setBearerAuth(token))
                    .retrieve()
                    .bodyToFlux(Map.class)
                    .map(repo -> new RepositorioDTO(
                            (String) repo.get("name"),
                            (String) repo.get("description"),
                            (String) repo.get("html_url"),
                            (String) repo.get("language")
                    ))
                    .collectList()
                    .block();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }
}