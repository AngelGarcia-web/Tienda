package com.angelgarcia.tienda.repository;

import com.angelgarcia.tienda.entity.Ventas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentasRepository extends JpaRepository<Ventas, Integer> {
}
