package com.angelgarcia.tienda.repository;

import com.angelgarcia.tienda.entity.Productos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductosRepository extends JpaRepository<Productos, Integer> {
}
