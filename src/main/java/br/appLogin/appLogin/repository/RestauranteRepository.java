package br.appLogin.appLogin.repository;

import br.appLogin.appLogin.Model.Nutricionista;
import br.appLogin.appLogin.Model.Restaurante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestauranteRepository extends JpaRepository<Restaurante, Long> {
}
