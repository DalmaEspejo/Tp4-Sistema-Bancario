package com.SistemaBancario.models;


public class CajaAhorro extends Cuenta {

    private double tasaInteres;

    public CajaAhorro(String cbu, double saldo, double tasaInteres) {
        super(cbu, saldo);
        this.tasaInteres = tasaInteres;
    }

    public void aplicarInteres() {

        double interes = getSaldo() * tasaInteres;
        depositar(interes);
    }

    @Override
    public String getTipo() {
        return "Caja de Ahorro";
    }
}