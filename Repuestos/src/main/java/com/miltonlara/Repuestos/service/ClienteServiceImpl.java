package com.miltonlara.Repuestos.service;

import com.miltonlara.Repuestos.model.Cliente;
import com.miltonlara.Repuestos.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    @Override
    public Optional<Cliente> buscarPorCodigo(Integer codigo_cliente) {
        return clienteRepository.findById(codigo_cliente);
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente actualizar(Integer codigo_cliente, Cliente cliente) {
        return clienteRepository.findById(codigo_cliente).map(c -> {
            c.setNombre(cliente.getNombre());
            c.setApellido(cliente.getApellido());
            c.setCorreo(cliente.getCorreo());
            c.setTelefono(cliente.getTelefono());
            return clienteRepository.save(c);
        }).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    @Override
    public void eliminar(Integer codigo_cliente) {
        clienteRepository.deleteById(codigo_cliente);
    }


}

