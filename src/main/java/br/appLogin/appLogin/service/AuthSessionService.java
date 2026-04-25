package br.appLogin.appLogin.service;

import br.appLogin.appLogin.Model.Usuario;
import br.appLogin.appLogin.repository.UsuarioRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.io.UnsupportedEncodingException;

@Service
public class AuthSessionService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuario requireAuthenticatedUser(HttpServletRequest request) {
        String usuarioId;

        try {
            usuarioId = CookieService.getCookie(request, "usuarioId");
        } catch (UnsupportedEncodingException exception) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Sessao invalida");
        }

        if (usuarioId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Nao autenticado");
        }

        Usuario usuario = usuarioRepository.findById(Long.parseLong(usuarioId));
        if (usuario == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Sessao invalida");
        }

        return usuario;
    }
}
