package br.appLogin.appLogin.service;

import br.appLogin.appLogin.Model.Nutricionista;
import br.appLogin.appLogin.Model.Restaurante;
import br.appLogin.appLogin.Model.Usuario;
import br.appLogin.appLogin.Model.Visita;
import br.appLogin.appLogin.repository.NutricionistaRepository;
import br.appLogin.appLogin.repository.RestauranteRepository;
import br.appLogin.appLogin.repository.VisitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class VisitaService {


    @Autowired
    private NutricionistaRepository nutricionistaRepository;

    @Autowired
    private RestauranteRepository restauranteRepository;
    @Autowired
    private VisitaRepository visitaRepository;

    public Visita agendar(Long nutricionistaId, Long restauranteId, LocalDate data, LocalTime hora){
        Nutricionista nutri = nutricionistaRepository.findById(nutricionistaId)
                .orElseThrow(() -> new RuntimeException("Nutricionista Não encontrado"));

        Restaurante rest = restauranteRepository.findById(restauranteId)
                .orElseThrow(()-> new RuntimeException("Restaurante não encontrado"));

        //Regra de negocio
        boolean conflito = visitaRepository
                .findAll()
                .stream()
                .anyMatch(v ->
                        v.getNutricionista().getId().equals(nutricionistaId) &&
                        v.getData().equals(data) &&
                        v.getHora().equals(hora)
                );
        if(conflito){
            throw new RuntimeException("Já existe uma visita nesse horário");
        }


        Visita visita = new Visita();
        visita.setNutricionista(nutri);
        visita.setRestaurante(rest);
        visita.setData(data);
        visita.setHora(hora);
        visita.setStatus(StatusVisita.AGENDADAS.getLabel());


        return visitaRepository.save(visita);

    }

    public List<Visita> listarTodas(){
        return visitaRepository.findAll();
    }

    public Visita atualizarStatus(Long visitaId, String status) {
        Visita visita = visitaRepository.findById(visitaId)
                .orElseThrow(() -> new RuntimeException("Visita nao encontrada"));

        visita.setStatus(StatusVisita.normalize(status));
        return visitaRepository.save(visita);
    }


}
