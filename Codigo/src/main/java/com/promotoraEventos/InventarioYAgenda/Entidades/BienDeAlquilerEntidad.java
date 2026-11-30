package com.promotoraEventos.InventarioYAgenda.Entidades;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name = "BIEN_DE_ALQUILER")
public class BienDeAlquilerEntidad {
    @Id 
    @GeneratedValue(strategy = GenerationType.UUID)
    private String folio;

    private String modelo;
    private Integer clasificacion;
    private Double precioRentaPorDia;
    private Integer estado;
    
    public BienDeAlquilerEntidad() {
    }

    

    public BienDeAlquilerEntidad(String folio, String modelo, Integer clasificacion, Double precioRentaPorDia,
            Integer estado) {
        this.folio = folio;
        this.modelo = modelo;
        this.clasificacion = clasificacion;
        this.precioRentaPorDia = precioRentaPorDia;
        this.estado = estado;
    }



    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(Integer clasificacion) {
        this.clasificacion = clasificacion;
    }

    public Double getPrecioRentaPorDia() {
        return precioRentaPorDia;
    }

    public void setPrecioRentaPorDia(Double precioRentaPorDia) {
        this.precioRentaPorDia = precioRentaPorDia;
    }

    public Integer getEstado() {
        return estado;
    }

    public void setEstado(Integer estado) {
        this.estado = estado;
    }

    

}
