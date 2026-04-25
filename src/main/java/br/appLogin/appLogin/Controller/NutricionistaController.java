package br.appLogin.appLogin.Controller;

import br.appLogin.appLogin.Model.Nutricionista;
import br.appLogin.appLogin.service.AuthSessionService;
import br.appLogin.appLogin.service.NutricionistaService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/nutricionistas")
public class NutricionistaController {

    @Autowired
    private NutricionistaService nutricionistaService;
    @Autowired
    private AuthSessionService authSessionService;


    @PostMapping
    public Nutricionista criar(@RequestBody Nutricionista nutricionista, HttpServletRequest request) {
        authSessionService.requireAuthenticatedUser(request);
        return nutricionistaService.salvar(nutricionista);
    }
    @GetMapping
    public List<Nutricionista> listar(HttpServletRequest request){
        authSessionService.requireAuthenticatedUser(request);
        return nutricionistaService.listarTodos();
    }
    @GetMapping("/{id}")
    public Nutricionista buscar(@PathVariable Long id, HttpServletRequest request) {
        authSessionService.requireAuthenticatedUser(request);
        return nutricionistaService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id, HttpServletRequest request) {
        authSessionService.requireAuthenticatedUser(request);
        nutricionistaService.deletar(id);
    }




}
