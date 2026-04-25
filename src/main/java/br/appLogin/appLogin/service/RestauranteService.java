package br.appLogin.appLogin.service;

import br.appLogin.appLogin.Model.Restaurante;
import br.appLogin.appLogin.repository.RestauranteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestauranteService {

    @Autowired
    private RestauranteRepository restauranteRepository;

    public Restaurante salvar(Restaurante restaurante){
        return restauranteRepository.save(restaurante);
    }

    public List<Restaurante> listarTodos(){
        return restauranteRepository.findAll();
    }

    public Restaurante buscarPorId(long id){
        return restauranteRepository.findById(id).
                orElseThrow(() -> new RuntimeException("Restaurante não encontrado"));
    }


}
