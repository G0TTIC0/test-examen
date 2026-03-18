package com.evaluacion.gestion.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UsuarioDTO {
    private String username;
    private String email;
    private String avatarUrl;
    private String authProvider;

    public UsuarioDTO(String username, String email, String avatarUrl, String authProvider) {
        this.username = username;
        this.email = email;
        this.avatarUrl = avatarUrl;
        this.authProvider = authProvider;
    }
}