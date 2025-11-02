package com.proyecto.carrito.repository;

import com.proyecto.carrito.model.CarritoItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CarritoItemRepository extends JpaRepository<CarritoItem, Long> {
  List<CarritoItem> findByCodUsuario(String codUsuario);
  void deleteByCodUsuario(String codUsuario);
  Optional<CarritoItem> findByCodUsuarioAndProducto_IdProducto(String codUsuario, Long idProducto);
}
