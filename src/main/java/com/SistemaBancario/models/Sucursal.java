package com.SistemaBancario.models;

import lombok.Getter;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Sucursal {

    private Long id;
    private String nombre;
    private String direccion;

    // Agregación
    private List<Cliente> clientes;

    public Sucursal(Long id, String nombre, String direccion) {

        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.clientes = new ArrayList<>();
    }

    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
    }
}