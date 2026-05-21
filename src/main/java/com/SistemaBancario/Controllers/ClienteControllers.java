package com.SistemaBancario.Controllers;

import com.SistemaBancario.models.Cuenta;
import com.SistemaBancario.service.ClienteService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteControllers {

    private final ClienteService clienteService;

    public ClienteControllers(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    // GET /clientes/{dni}/cuentas
    @GetMapping("/{dni}/cuentas")
    public List<Cuenta> getCuentasPorCliente(@PathVariable String dni) {
        return clienteService.getCuentasPorCliente(dni);
    }
}