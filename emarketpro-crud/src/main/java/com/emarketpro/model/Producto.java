package com.emarketpro.model;

/**
 * Entidad que representa un producto del catalogo.
 * Mapea a la tabla 'producto' en la base de datos.
 */
public class Producto {

    private int idProducto;
    private String nombreArticulo;
    private double precioUnitario;
    private int cantidadStock;
    private boolean activo;

    public Producto() {
    }

    public Producto(String nombreArticulo, double precioUnitario, int cantidadStock) {
        this.nombreArticulo = nombreArticulo;
        this.precioUnitario = precioUnitario;
        this.cantidadStock = cantidadStock;
        this.activo = true;
    }

    public Producto(int idProducto, String nombreArticulo, double precioUnitario,
                    int cantidadStock, boolean activo) {
        this.idProducto = idProducto;
        this.nombreArticulo = nombreArticulo;
        this.precioUnitario = precioUnitario;
        this.cantidadStock = cantidadStock;
        this.activo = activo;
    }

    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public String getNombreArticulo() { return nombreArticulo; }
    public void setNombreArticulo(String nombreArticulo) { this.nombreArticulo = nombreArticulo; }

    public double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }

    public int getCantidadStock() { return cantidadStock; }
    public void setCantidadStock(int cantidadStock) { this.cantidadStock = cantidadStock; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return String.format(
            "Producto[id=%d, nombre=%s, precio=%.2f, stock=%d, activo=%s]",
            idProducto, nombreArticulo, precioUnitario, cantidadStock, activo
        );
    }
}
