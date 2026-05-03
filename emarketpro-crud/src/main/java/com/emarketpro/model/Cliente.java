package com.emarketpro.model;

/**
 * Entidad que representa un cliente.
 * Mapea a la tabla 'cliente' en la base de datos.
 */
public class Cliente {

    private int idCliente;
    private String nombreCliente;
    private String correo;
    private String telefono;
    private boolean activo;

    public Cliente() {
    }

    public Cliente(String nombreCliente, String correo, String telefono) {
        this.nombreCliente = nombreCliente;
        this.correo = correo;
        this.telefono = telefono;
        this.activo = true;
    }

    public Cliente(int idCliente, String nombreCliente, String correo,
                   String telefono, boolean activo) {
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.correo = correo;
        this.telefono = telefono;
        this.activo = activo;
    }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return String.format(
            "Cliente[id=%d, nombre=%s, correo=%s, telefono=%s, activo=%s]",
            idCliente, nombreCliente, correo, telefono, activo
        );
    }
}
