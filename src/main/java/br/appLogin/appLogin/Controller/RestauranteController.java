package br.appLogin.appLogin.Controller;

import br.appLogin.appLogin.Model.Restaurante;
import br.appLogin.appLogin.service.AuthSessionService;
import br.appLogin.appLogin.service.RestauranteService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurantes")

public class RestauranteController {

    @Autowired
    private RestauranteService restauranteService;
    @Autowired
    private AuthSessionService authSessionService;

    @PostMapping
    public Restaurante criar(@RequestBody Restaurante restaurante, HttpServletRequest request){
        authSessionService.requireAuthenticatedUser(request);
        return restauranteService.salvar(restaurante);
    }
    @GetMapping

    public List<Restaurante> listar(HttpServletRequest request){
        authSessionService.requireAuthenticatedUser(request);
        return restauranteService.listarTodos();
    }


}
