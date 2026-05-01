package com.angelgarcia.tienda.repository;

import com.angelgarcia.tienda.entity.Clientes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientesRepository extends JpaRepository<Clientes, Long> {
}
