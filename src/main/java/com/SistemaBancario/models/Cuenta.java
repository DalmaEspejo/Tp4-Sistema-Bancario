package com.SistemaBancario.models;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

@Getter
public abstract class Cuenta {
    private String cbu;
    private double saldo;
    private List<Movimiento> historial;

    public Cuenta(String cbu, double saldo) {
        this.cbu = cbu;
        this.saldo = saldo;
        this.historial = new ArrayList<>();
    }

    public void depositar(double monto) {
        saldo += monto;
        historial.add(new Movimiento(
            java.time.LocalDate.now(), monto, "Deposito"
        ));
    }

    public void extraer(double monto) {
        if (saldo >= monto) {
            saldo -= monto;
            historial.add(new Movimiento(
                java.time.LocalDate.now(), monto, "Extraccion"
            ));
        }
    }

    public abstract String getTipo();
    // ← getHistorial() va, Lombok lo genera con @Getter
}