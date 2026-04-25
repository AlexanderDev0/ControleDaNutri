package br.appLogin.appLogin.Controller;

import br.appLogin.appLogin.DTO.AuthResponseDTO;
import br.appLogin.appLogin.DTO.LoginRequestDTO;
import br.appLogin.appLogin.Model.Usuario;
import br.appLogin.appLogin.repository.UsuarioRepository;
import br.appLogin.appLogin.service.CookieService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequestDTO loginRequest,
                                   HttpServletResponse response) throws UnsupportedEncodingException {
        Usuario usuarioLogado = usuarioRepository.login(loginRequest.getEmail(), loginRequest.getSenha());

        if (usuarioLogado == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Usuario invalido"));
        }

        CookieService.setCookie(response, "usuarioId", String.valueOf(usuarioLogado.getId()), 10000);
        CookieService.setCookie(response, "nomeUsuario", usuarioLogado.getNome(), 10000);

        return ResponseEntity.ok(toResponse(usuarioLogado));
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register(@Valid @RequestBody Usuario usuario) {
        Usuario salvo = usuarioRepository.save(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(salvo));
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(HttpServletRequest request) throws UnsupportedEncodingException {
        String usuarioId = CookieService.getCookie(request, "usuarioId");
        if (usuarioId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Nao autenticado"));
        }

        Usuario usuario = usuarioRepository.findById(Long.parseLong(usuarioId));
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Sessao invalida"));
        }

        return ResponseEntity.ok(toResponse(usuario));
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(HttpServletResponse response) {
        Cookie usuarioId = new Cookie("usuarioId", "");
        usuarioId.setMaxAge(0);
        usuarioId.setPath("/");
        usuarioId.setHttpOnly(true);

        Cookie nomeUsuario = new Cookie("nomeUsuario", "");
        nomeUsuario.setMaxAge(0);
        nomeUsuario.setPath("/");
        nomeUsuario.setHttpOnly(true);

        response.addCookie(usuarioId);
        response.addCookie(nomeUsuario);

        return ResponseEntity.ok(Map.of("message", "Logout realizado"));
    }

    private AuthResponseDTO toResponse(Usuario usuario) {
        return new AuthResponseDTO(usuario.getId(), usuario.getNome(), usuario.getEmail());
    }
}
