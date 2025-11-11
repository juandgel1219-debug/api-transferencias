package com.example.dependencias.service;

import com.example.dependencias.domain.Cuenta;
import com.example.dependencias.domain.Transferencia;
import com.example.dependencias.repo.CuentaRepo;
import com.example.dependencias.repo.TransferenciaRepo;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@Service
public class TransferService {

    private final CuentaRepo cuentaRepo;
    private final TransferenciaRepo transferenciaRepo;
    private final DatabaseClient db;

    public TransferService(CuentaRepo cuentaRepo, TransferenciaRepo transferenciaRepo, DatabaseClient db) {
        this.cuentaRepo = cuentaRepo;
        this.transferenciaRepo = transferenciaRepo;
        this.db = db;
    }

    @Transactional
    public Mono<Transferencia> transferir(String desde, String hacia, BigDecimal monto) {
        if (desde.equals(hacia)) {
            return Mono.error(new IllegalArgumentException("No se puede transferir a la misma cuenta"));
        }

        return Mono.zip(cuentaRepo.findByNumero(desde), cuentaRepo.findByNumero(hacia))
                .flatMap(tuple -> {
                    Cuenta origen = tuple.getT1();
                    Cuenta destino = tuple.getT2();

                    if (origen == null || destino == null)
                        return Mono.error(new IllegalArgumentException("Cuenta no encontrada"));
                    if (origen.getSaldo().compareTo(monto) < 0)
                        return Mono.error(new IllegalArgumentException("Saldo insuficiente"));

                    return db.sql("UPDATE cuenta SET saldo = saldo - :m WHERE id = :id")
                            .bind("m", monto).bind("id", origen.getId())
                            .fetch().rowsUpdated()
                            .then(db.sql("UPDATE cuenta SET saldo = saldo + :m WHERE id = :id")
                                    .bind("m", monto).bind("id", destino.getId())
                                    .fetch().rowsUpdated())
                            .then(Mono.defer(() -> {
                                Transferencia t = new Transferencia();
                                t.setIdDesde(origen.getId());
                                t.setIdHasta(destino.getId());
                                t.setMonto(monto);
                                t.setEstado("EXITOSA");
                                return transferenciaRepo.save(t);
                            }));
                });
    }
}
