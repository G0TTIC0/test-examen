package com.evaluacion.gestion.service;

import com.evaluacion.gestion.model.Usuario;
import com.evaluacion.gestion.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        String githubId = oAuth2User.getAttribute("id").toString();
        String token = userRequest.getAccessToken().getTokenValue();

        Usuario usuario = usuarioRepository.findByGithubId(githubId)
                .orElse(new Usuario());

        usuario.setGithubId(githubId);
        usuario.setUsername(oAuth2User.getAttribute("login"));
        usuario.setEmail(oAuth2User.getAttribute("email"));
        usuario.setAvatarUrl(oAuth2User.getAttribute("avatar_url"));
        usuario.setAccessToken(token);
        usuario.setAuthProvider("GITHUB");
        usuario.setRole("ROLE_USER");

        if (usuario.getFechaRegistro() == null) {
            usuario.setFechaRegistro(LocalDateTime.now());
        }

        usuarioRepository.save(usuario); // Tarea 60
        return oAuth2User;
    }
}