package com.miltonlara.Repuestos.controller;

import com.miltonlara.Repuestos.model.Cliente;
import com.miltonlara.Repuestos.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<Cliente> listar() {
        return clienteService.listar();
    }

    @GetMapping("/{codigoCliente}")
    public Cliente buscarPorCodigo(@PathVariable Integer codigoCliente) {
        return clienteService.buscarPorCodigo(codigoCliente)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    @PostMapping
    public Cliente guardar(@RequestBody Cliente cliente) {
        return clienteService.guardar(cliente);
    }

    @PutMapping("/{codigoCliente}")
    public Cliente actualizar(@PathVariable Integer codigoCliente, @RequestBody Cliente cliente) {
        return clienteService.actualizar(codigoCliente, cliente);
    }

    @DeleteMapping("/{codigoCliente}")
    public void eliminar(@PathVariable Integer codigoCliente) {
        clienteService.eliminar(codigoCliente);
    }

}
