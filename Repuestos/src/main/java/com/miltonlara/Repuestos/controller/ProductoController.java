package com.miltonlara.Repuestos.controller;

import com.miltonlara.Repuestos.model.Producto;
import com.miltonlara.Repuestos.service.ProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<Producto> listar() {
        return productoService.listar();
    }

    @GetMapping("/{codigo_producto}")
    public Producto buscarPorCodigo(@PathVariable("codigo_producto") Integer codigo_producto) {
        return productoService.buscarPorCodigo(codigo_producto)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    @PostMapping
    public Producto guardar(@RequestBody Producto producto) {
        return productoService.guardar(producto);
    }

    @PutMapping("/{codigo_producto}")
    public Producto actualizar(@PathVariable("codigo_producto") Integer codigo_producto, @RequestBody Producto producto) {
        return productoService.actualizar(codigo_producto, producto);
    }

    @DeleteMapping("/{codigo_producto}")
    public void eliminar(@PathVariable("codigo_producto") Integer codigo_producto) {
        productoService.eliminar(codigo_producto);
    }
}
