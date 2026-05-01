package com.angelgarcia.tienda.service;

import com.angelgarcia.tienda.entity.DetallesVenta;

import java.util.List;

public interface DetallesVentaService {
    List<DetallesVenta> listar();
    DetallesVenta crear(DetallesVenta detallesVenta);
    DetallesVenta actualizar(DetallesVenta detallesVenta, Integer codigoDetalleVenta);
    DetallesVenta buscarPorId(Integer codigoDetalleVenta);
    void eliminar(Integer codigoDetalleVenta);
}
