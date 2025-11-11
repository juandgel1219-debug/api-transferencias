package com.example.dependencias.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table("transferencia")
public class Transferencia {
    @Id
    private Integer id;
    private Integer idDesde;
    private Integer idHasta;
    private BigDecimal monto;
    private String estado;
    private String idempotencia;
    private LocalDateTime creadoEn;

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getIdDesde() { return idDesde; }
    public void setIdDesde(Integer idDesde) { this.idDesde = idDesde; }
    public Integer getIdHasta() { return idHasta; }
    public void setIdHasta(Integer idHasta) { this.idHasta = idHasta; }
    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getIdempotencia() { return idempotencia; }
    public void setIdempotencia(String idempotencia) { this.idempotencia = idempotencia; }
    public LocalDateTime getCreadoEn() { return creadoEn; }
    public void setCreadoEn(LocalDateTime creadoEn) { this.creadoEn = creadoEn; }
}
