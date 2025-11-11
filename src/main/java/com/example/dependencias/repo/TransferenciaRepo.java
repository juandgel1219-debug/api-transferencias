package com.example.dependencias.repo;

import com.example.dependencias.domain.Transferencia;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface TransferenciaRepo extends ReactiveCrudRepository<Transferencia, Integer> {
    Flux<Transferencia> findByIdDesdeOrIdHastaOrderByCreadoEnDesc(Integer idDesde, Integer idHasta);
}
