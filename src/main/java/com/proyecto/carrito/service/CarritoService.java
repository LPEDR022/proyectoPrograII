package com.proyecto.carrito.service;

import com.proyecto.carrito.model.CarritoItem;
import com.proyecto.carrito.model.Producto;
import com.proyecto.carrito.repository.CarritoItemRepository;
import com.proyecto.carrito.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class CarritoService {

    private final CarritoItemRepository cartRepo;
    private final ProductoRepository prodRepo;

    public CarritoService(CarritoItemRepository cartRepo, ProductoRepository prodRepo) {
        this.cartRepo = cartRepo;
        this.prodRepo = prodRepo;
    }

    public List<CarritoItem> listar(String codUsr) {
        return cartRepo.findByCodUsuario(codUsr);
    }

    @Transactional
    public CarritoItem agregar(String codUsr, Long idProducto, int cantidad) {
        
        // Buscar producto existente
        Producto p = prodRepo.findById(idProducto).orElseThrow();

        // Buscar si el usuario ya tiene ese producto en el carrito
        Optional<CarritoItem> existente = cartRepo.findByCodUsuarioAndProducto_IdProducto(codUsr, idProducto);

        CarritoItem item;
        if (existente.isPresent()) {
            item = existente.get();
        } else {
            item = new CarritoItem();
            item.setCodUsuario(codUsr);
            item.setProducto(p);
            item.setCantidad(0);
            item.setPrecioUnitario(p.getPrecio());
        }

        item.setCantidad(item.getCantidad() + cantidad);
        return cartRepo.save(item);
    }

    @Transactional
    public void eliminarItem(String codUsr, Long idProducto) {
        Optional<CarritoItem> existente = cartRepo.findByCodUsuarioAndProducto_IdProducto(codUsr, idProducto);
        if (existente.isPresent()) {
            cartRepo.delete(existente.get());
        }
    }

    @Transactional
    public void vaciar(String codUsr) {
        cartRepo.deleteByCodUsuario(codUsr);
    }

    public BigDecimal total(String codUsr) {
        List<CarritoItem> items = listar(codUsr);
        BigDecimal total = BigDecimal.ZERO;
        for (CarritoItem i : items) {
            BigDecimal subtotal = i.getPrecioUnitario().multiply(BigDecimal.valueOf(i.getCantidad()));
            total = total.add(subtotal);
        }
        return total;
    }
}
