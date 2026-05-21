package com.SistemaBancario.models;

import java.time.LocalDate;

public class Movimiento {

    private LocalDate fecha;
    private double monto;
    private String detalle;

    public Movimiento(LocalDate fecha, double monto, String detalle) {
        this.fecha = fecha;
        this.monto = monto;
        this.detalle = detalle;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public double getMonto() {
        return monto;
    }

    public String getDetalle() {
        return detalle;
    }
}