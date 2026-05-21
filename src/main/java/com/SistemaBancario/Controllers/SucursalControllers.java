package com.SistemaBancario.Controllers;

import com.SistemaBancario.models.Cliente;
import com.SistemaBancario.service.SucursalService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/sucursales")
public class SucursalControllers {

    private final SucursalService sucursalService;

    public SucursalControllers(SucursalService sucursalService) {
        this.sucursalService = sucursalService;
    }

    // GET /sucursales/{id}/clientes
    @GetMapping("/{id}/clientes")
    public List<Cliente> getClientesPorSucursal(@PathVariable Long id) {
        return sucursalService.getClientesPorSucursal(id);
    }
}