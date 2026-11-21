package com.pucp.Beans;

public class EquipoRed {

    private String id_equipo;
    private String hostname;
    private String tipo;
    private String ip_gestion;
    private String estado;
    private int fecha_alta;
    private String id_sede;

    public String getId_equipo() {
        return id_equipo;
    }

    public void setId_equipo(String id_equipo) {
        this.id_equipo = id_equipo;
    }

    public String getHostname() {
        return hostname;
    }

    public void setHostname(String hostname) {
        this.hostname = hostname;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getIp_gestion() {
        return ip_gestion;
    }

    public void setIp_gestion(String ip_gestion) {
        this.ip_gestion = ip_gestion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getFecha_alta() {
        return fecha_alta;
    }

    public void setFecha_alta(int fecha_alta) {
        this.fecha_alta = fecha_alta;
    }

    public String getId_sede() {
        return id_sede;
    }

    public void setId_sede(String id_sede) {
        this.id_sede = id_sede;
    }
}
