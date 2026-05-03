package com.emarketpro.model;

import java.time.LocalDateTime;

/**
 * Entidad que representa una venta realizada a un cliente.
 * Relaciona un cliente y un producto. Mapea a la tabla 'venta'.
 */
public class Venta {

    private int idVenta;
    private int idCliente;
    private int idProducto;
    private int cantidad;
    private double total;
    private LocalDateTime fechaVenta;
    private boolean activo;

    public Venta() {
    }

    public Venta(int idCliente, int idProducto, int cantidad, double total) {
        this.idCliente = idCliente;
        this.idProducto = idProducto;
        this.cantidad = cantidad;
        this.total = total;
        this.activo = true;
    }

    public Venta(int idVenta, int idCliente, int idProducto, int cantidad,
                 double total, LocalDateTime fechaVenta, boolean activo) {
        this.idVenta = idVenta;
        this.idCliente = idCliente;
        this.idProducto = idProducto;
        this.cantidad = cantidad;
        this.total = total;
        this.fechaVenta = fechaVenta;
        this.activo = activo;
    }

    public int getIdVenta() { return idVenta; }
    public void setIdVenta(int idVenta) { this.idVenta = idVenta; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public LocalDateTime getFechaVenta() { return fechaVenta; }
    public void setFechaVenta(LocalDateTime fechaVenta) { this.fechaVenta = fechaVenta; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return String.format(
            "Venta[id=%d, idCliente=%d, idProducto=%d, cantidad=%d, total=%.2f, fecha=%s, activo=%s]",
            idVenta, idCliente, idProducto, cantidad, total, fechaVenta, activo
        );
    }
}
