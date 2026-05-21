package com.SistemaBancario.service;

import com.SistemaBancario.models.Cliente;
import com.SistemaBancario.models.Cuenta;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final SucursalService sucursalService;

    // Inyección de dependencia
    public ClienteService(SucursalService sucursalService) {
        this.sucursalService = sucursalService;
    }

    // Buscar cliente por DNI

    public Cliente buscarClientePorDni(String dni) {

        return sucursalService.getSucursales().stream()
                .flatMap(s -> s.getClientes().stream())
                .filter(c -> c.getDni().equals(dni))
                .findFirst()
                .orElse(null);
    }

    // Obtener cuentas de un cliente

    public List<Cuenta> getCuentasPorCliente(String dni) {

        Cliente cliente = buscarClientePorDni(dni);

        if (cliente != null) {
            return cliente.getCuentas();
        }

        return List.of();
    }
}