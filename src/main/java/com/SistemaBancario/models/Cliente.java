package com.SistemaBancario.models;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

@Getter
public class Cliente {
    private String nombre;
    private String dni;
    private String email;

    private List<Cuenta> cuentas;

    public Cliente(String nombre, String dni, String email) {
        this.nombre = nombre;
        this.dni = dni;
        this.email = email;
        this.cuentas = new ArrayList<>();
    }

    public void agregarCuenta(Cuenta cuenta) {
        cuentas.add(cuenta);
    }
    
}