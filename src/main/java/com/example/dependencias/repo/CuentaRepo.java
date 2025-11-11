package com.example.dependencias.repo;

import com.example.dependencias.domain.Cuenta;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface CuentaRepo extends ReactiveCrudRepository<Cuenta, Integer> {
    Mono<Cuenta> findByNumero(String numero);
}
