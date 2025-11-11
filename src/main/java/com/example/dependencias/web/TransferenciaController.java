package com.example.dependencias.web;

import com.example.dependencias.domain.Transferencia;
import com.example.dependencias.repo.CuentaRepo;
import com.example.dependencias.repo.TransferenciaRepo;
import com.example.dependencias.service.TransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/transferencias")
@RequiredArgsConstructor
public class TransferenciaController {

    private final TransferService transferService;
    private final CuentaRepo cuentaRepo;
    private final TransferenciaRepo transferenciaRepo;

    /** Crear transferencia */
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Mono<Transferencia> crear(@RequestBody Map<String, Object> body) {
        String desde = String.valueOf(body.get("desde"));
        String hacia = String.valueOf(body.get("hacia"));
        BigDecimal monto = new BigDecimal(String.valueOf(body.get("monto")));
        return transferService.transferir(desde, hacia, monto);
    }

    /** Listar transferencias por número de cuenta */
    @GetMapping("/cuenta/{numero}")
    public Flux<Transferencia> listarPorCuenta(@PathVariable String numero) {
        return cuentaRepo.findByNumero(numero)
                .flatMapMany(c ->
                        transferenciaRepo.findByIdDesdeOrIdHastaOrderByCreadoEnDesc(c.getId(), c.getId()));
    }

    /** Listar todas las transferencias */
    @GetMapping
    public Flux<Transferencia> listarTodas() {
        return transferenciaRepo.findAll();
    }
}

