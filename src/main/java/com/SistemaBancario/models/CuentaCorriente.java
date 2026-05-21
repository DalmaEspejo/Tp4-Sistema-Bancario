package com.SistemaBancario.models;

import lombok.Getter;

@Getter
public class CuentaCorriente extends Cuenta {

    private double limiteDescubierto;

    public CuentaCorriente(String cbu,double saldo,double limiteDescubierto) {
        super(cbu, saldo);
        this.limiteDescubierto = limiteDescubierto;
    }

    @Override
    public String getTipo() {
    return "Cuenta Corriente";
}

}