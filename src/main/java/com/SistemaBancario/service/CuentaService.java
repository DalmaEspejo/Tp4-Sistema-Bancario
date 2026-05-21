package com.SistemaBancario.service;

import com.SistemaBancario.models.Cuenta;
import com.SistemaBancario.models.Movimiento;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CuentaService {

    private final SucursalService sucursalService;

    public CuentaService(SucursalService sucursalService) {
        this.sucursalService = sucursalService;
    }

    // Buscar cuenta por CBU

    public Cuenta buscarCuentaPorCbu(String cbu) {

        return sucursalService.getSucursales().stream()
                .flatMap(s -> s.getClientes().stream())
                .flatMap(c -> c.getCuentas().stream())
                .filter(cuenta -> cuenta.getCbu().equals(cbu))
                .findFirst()
                .orElse(null);
    }

    // Obtener movimientos de una cuenta

    public List<Movimiento> getMovimientosPorCuenta(String cbu) {

        Cuenta cuenta = buscarCuentaPorCbu(cbu);

        if (cuenta != null) {
            return cuenta.getHistorial();
        }

        return List.of();
    }
}