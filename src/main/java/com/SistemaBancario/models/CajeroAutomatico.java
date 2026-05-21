package com.SistemaBancario.models;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CajeroAutomatico {

    private String ubicacion;

    // Dependencia
    public double consultarSaldo(Cuenta cuenta) {
        return cuenta.getSaldo();
    }
}