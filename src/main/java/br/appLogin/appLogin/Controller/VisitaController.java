package br.appLogin.appLogin.Controller;


import br.appLogin.appLogin.DTO.StatusVisitaDTO;
import br.appLogin.appLogin.DTO.VisitaDTO;
import br.appLogin.appLogin.Model.Visita;
import br.appLogin.appLogin.service.AuthSessionService;
import br.appLogin.appLogin.service.VisitaService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/visitas")
public class VisitaController {
    @Autowired
    private VisitaService visitaService;
    @Autowired
    private AuthSessionService authSessionService;

    @PostMapping
    public Visita agendar(@RequestBody VisitaDTO dto, HttpServletRequest request){
        authSessionService.requireAuthenticatedUser(request);
        return visitaService.agendar(
                dto.getNutricionistaId(),
                dto.getRestauranteId(),
                dto.getData(),
                dto.getHora()
        );
    }

    @GetMapping
    public List<Visita> listar(HttpServletRequest request){
        authSessionService.requireAuthenticatedUser(request);
        return (visitaService.listarTodas());
    }

    @PatchMapping("/{id}/status")
    public Visita atualizarStatus(@PathVariable Long id,
                                  @Valid @RequestBody StatusVisitaDTO dto,
                                  HttpServletRequest request) {
        authSessionService.requireAuthenticatedUser(request);
        return visitaService.atualizarStatus(id, dto.getStatus());
    }

}
