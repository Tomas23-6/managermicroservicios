package com.ps.comercializacion.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "comercializaciones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Comercializacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "codigo_transaccion", nullable = false, unique = true, length = 50)
    private String codigoTransaccion;

    @Column(name = "fecha_venta", nullable = false)
    private LocalDate fechaVenta;

    @Column(name = "monto_total", nullable = false)
    private Double montoTotal;

    @Column(nullable = false, length = 150)
    private String comprador;

    @Column(name = "ganado_id", nullable = false)
    private Integer ganadoId;
}