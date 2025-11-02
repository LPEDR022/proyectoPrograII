package com.proyecto.carrito.service;

import com.proyecto.carrito.model.Producto;
import com.proyecto.carrito.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {
  private final ProductoRepository repo;
  public ProductoService(ProductoRepository repo) { this.repo = repo; }

  public List<Producto> listar() { return repo.findAll(); }
  public Producto obtener(Long id) { return repo.findById(id).orElseThrow(); }
}
