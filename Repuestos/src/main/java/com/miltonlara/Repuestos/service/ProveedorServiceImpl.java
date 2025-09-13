package com.miltonlara.Repuestos.service;

import com.miltonlara.Repuestos.model.Proveedor;
import com.miltonlara.Repuestos.repository.ProveedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public ProveedorServiceImpl(ProveedorRepository proveedorRepository) {
        this.proveedorRepository = proveedorRepository;
    }

    @Override
    public List<Proveedor> listar() {
        return proveedorRepository.findAll();
    }

    @Override
    public Optional<Proveedor> buscarPorCodigo(Integer codigo_proveedor) {
        return proveedorRepository.findById(codigo_proveedor);
    }

    @Override
    public Proveedor guardar(Proveedor proveedor) {
        return proveedorRepository.save(proveedor);
    }

    @Override
    public Proveedor actualizar(Integer codigo_proveedor, Proveedor proveedor) {
        return proveedorRepository.findById(codigo_proveedor).map(p -> {
            p.setNombreProveedor(proveedor.getNombreProveedor());
            p.setContacto(proveedor.getContacto());
            p.setTelefono(proveedor.getTelefono());
            return proveedorRepository.save(p);
        }).orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));
    }

    @Override
    public void eliminar(Integer codigo_proveedor) {
        proveedorRepository.deleteById(codigo_proveedor);
    }
}
