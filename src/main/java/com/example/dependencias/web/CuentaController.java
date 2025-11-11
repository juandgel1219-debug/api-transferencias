package com.example.dependencias.web;

import com.example.dependencias.domain.Cuenta;
import com.example.dependencias.repo.CuentaRepo;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaController {

    private final CuentaRepo repo;

    public CuentaController(CuentaRepo repo) { this.repo = repo; }

    @GetMapping
    public Flux<Cuenta> listar() { return repo.findAll(); }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Mono<Cuenta> crear(@RequestBody Map<String, Object> body) {
        String numero = body.get("numero").toString();
        BigDecimal saldo = new BigDecimal(body.get("saldo").toString());
        Cuenta c = new Cuenta();
        c.setNumero(numero);
        c.setSaldo(saldo);
        return repo.save(c);
    }
}

