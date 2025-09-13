package com.miltonlara.Repuestos.service;

import com.miltonlara.Repuestos.model.Venta;
import com.miltonlara.Repuestos.repository.ClienteRepository;
import com.miltonlara.Repuestos.repository.ProductoRepository;
import com.miltonlara.Repuestos.repository.VentaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;

    public VentaServiceImpl(VentaRepository ventaRepository,
                            ClienteRepository clienteRepository,
                            ProductoRepository productoRepository) {
        this.ventaRepository = ventaRepository;
        this.clienteRepository = clienteRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public List<Venta> listar() {
        return ventaRepository.findAll();
    }

    @Override
    public Optional<Venta> buscarPorCodigo(Integer codigo_venta) {
        return ventaRepository.findById(codigo_venta);
    }

    @Override
    public Venta guardar(Venta venta) {
        clienteRepository.findById(venta.getCliente().getCodigoCliente())
                .orElseThrow(() -> new RuntimeException("Cliente no existe"));
        productoRepository.findById(venta.getProducto().getCodigoProducto())
                .orElseThrow(() -> new RuntimeException("Producto no existe"));
        return ventaRepository.save(venta);
    }

    @Override
    public Venta actualizar(Integer codigo_venta, Venta venta) {
        return ventaRepository.findById(codigo_venta).map(v -> {
            v.setCantidad(venta.getCantidad());
            v.setFecha(venta.getFecha());
            v.setCliente(venta.getCliente());
            v.setProducto(venta.getProducto());
            return ventaRepository.save(v);
        }).orElseThrow(() -> new RuntimeException("Venta no encontrada"));
    }

    @Override
    public void eliminar(Integer codigo_venta) {
        ventaRepository.deleteById(codigo_venta);
    }
}
