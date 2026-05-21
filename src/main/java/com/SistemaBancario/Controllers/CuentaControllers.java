package com.SistemaBancario.Controllers;

import com.SistemaBancario.models.Movimiento;
import com.SistemaBancario.service.CuentaService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cuentas")
public class CuentaControllers {

    private final CuentaService cuentaService;

    public CuentaControllers(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    // GET /cuentas/{cbu}/movimientos
    @GetMapping("/{cbu}/movimientos")
    public List<Movimiento> getMovimientosPorCuenta(@PathVariable String cbu) {
        return cuentaService.getMovimientosPorCuenta(cbu);
    }
}