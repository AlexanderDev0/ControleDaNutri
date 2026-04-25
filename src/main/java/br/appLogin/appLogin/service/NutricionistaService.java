package br.appLogin.appLogin.service;

import br.appLogin.appLogin.Model.Nutricionista;
import br.appLogin.appLogin.repository.NutricionistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class NutricionistaService {

    @Autowired
    private NutricionistaRepository nutricionistaRepository;

    public Nutricionista salvar(@RequestBody Nutricionista nutricionista) {
        return nutricionistaRepository.save(nutricionista);
    }
    public List<Nutricionista> listarTodos(){
        return nutricionistaRepository.findAll();
    }

    public Nutricionista buscarPorId(Long id){
        return nutricionistaRepository.findById(id).orElse(null);
    }
    public void deletar(long id){
        nutricionistaRepository.deleteById(id);
    }



}
