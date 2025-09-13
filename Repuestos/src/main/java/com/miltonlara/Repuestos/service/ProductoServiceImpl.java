package com.miltonlara.Repuestos.service;

import com.miltonlara.Repuestos.model.Producto;
import com.miltonlara.Repuestos.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    @Override
    public Optional<Producto> buscarPorCodigo(Integer codigo_producto) {
        return productoRepository.findById(codigo_producto);
    }

    @Override
    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    @Override
    public Producto actualizar(Integer codigo_producto, Producto producto) {
        return productoRepository.findById(codigo_producto).map(p -> {
            p.setNombreProducto(producto.getNombreProducto());
            p.setDescripcion(producto.getDescripcion());
            p.setPrecio(producto.getPrecio());
            p.setStock(producto.getStock());
            p.setProveedor(producto.getProveedor());
            return productoRepository.save(p);
        }).orElseThrow(() -> new RuntimeException("Producto no encontrado con codigo_producto " + codigo_producto));
    }

    @Override
    public void eliminar(Integer codigo_producto) {
        productoRepository.deleteById(codigo_producto);
    }

}
