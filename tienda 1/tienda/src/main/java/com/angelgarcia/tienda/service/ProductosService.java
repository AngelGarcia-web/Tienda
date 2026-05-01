package com.angelgarcia.tienda.service;

import com.angelgarcia.tienda.entity.Productos;

import java.util.List;

public interface ProductosService {
    List<Productos> listar();
    Productos crear(Productos productos);
    Productos actualizar(Productos productos, Integer codigoProducto);
    Productos buscarPorId(Integer codigoProducto);
    void eliminar(Integer codigoProducto);
}
