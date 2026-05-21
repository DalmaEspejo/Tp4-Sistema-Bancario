package com.SistemaBancario.service;

import com.SistemaBancario.models.Sucursal;
import com.SistemaBancario.models.Cliente;
import com.SistemaBancario.models.CajaAhorro;
import com.SistemaBancario.models.CuentaCorriente;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

import java.util.ArrayList;
import java.util.List;

@Service
public class SucursalService {

    private final List<Sucursal> sucursales = new ArrayList<>();

    @PostConstruct
    public void cargarDatos() {

        // -------- CLIENTES --------

        Cliente c1 = new Cliente(
                "Javi Quiroga",
                "30000001",
                "javi@email.com"
        );

        Cliente c2 = new Cliente(
                "Emilia Mernes",
                "30000002",
                "emi@email.com"
        );

        Cliente c3 = new Cliente(
                "Carlos Bisbal",
                "30000003",
                "carlos@email.com"
        );

        // -------- CUENTAS --------

        CajaAhorro ca1 = new CajaAhorro(
                "0000111122223333",
                15000.0,
                0.05
        );

        CuentaCorriente cc1 = new CuentaCorriente(
                "0000444455556666",
                50000.0,
                10000.0
        );

        CajaAhorro ca2 = new CajaAhorro(
                "0000777788889999",
                8000.0,
                0.05
        );

        // -------- MOVIMIENTOS --------

        ca1.depositar(5000.0);
        ca1.extraer(1000.0);

        cc1.depositar(20000.0);
        cc1.extraer(3000.0);

        // -------- ASOCIAR CUENTAS A CLIENTES --------

        c1.agregarCuenta(ca1);
        c2.agregarCuenta(cc1);
        c3.agregarCuenta(ca2);

        // -------- SUCURSALES --------

        Sucursal s1 = new Sucursal(
                1L,
                "Central",
                "Av. Rivadavia 100"
        );

        s1.agregarCliente(c1);
        s1.agregarCliente(c2);

        Sucursal s2 = new Sucursal(
                2L,
                "Norte",
                "Av. Corrientes 500"
        );

        s2.agregarCliente(c3);

        // -------- GUARDAR EN LISTA --------

        sucursales.add(s1);
        sucursales.add(s2);
    }

    // Devuelve clientes de una sucursal

    public List<Cliente> getClientesPorSucursal(Long id) {

        return sucursales.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .map(Sucursal::getClientes)
                .orElse(new ArrayList<>());
    }

    // Buscar sucursal por ID

    public Sucursal buscarPorId(Long id) {

        return sucursales.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // Obtener todas las sucursales

    public List<Sucursal> getSucursales() {
        return sucursales;
    }
}