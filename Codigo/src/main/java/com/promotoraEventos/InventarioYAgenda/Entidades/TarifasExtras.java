package com.promotoraEventos.InventarioYAgenda.Entidades;

import java.io.Serializable;

import com.promotoraEventos.InventarioYAgenda.Entidades.AtributosCompuestos.ID_TarifasExtras;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "TARIFAS_EXTRAS")
@IdClass(ID_TarifasExtras.class) 
public class TarifasExtras implements Serializable{
    @Id 
    @ManyToOne 
    @JoinColumn(name="idRegistro") 
    private RegistroServicioDeRentaEntidad id;

    @Id 
    private Integer discriminante;

    private Double tarifa;

    public TarifasExtras(){}

    

    public TarifasExtras(RegistroServicioDeRentaEntidad id, Integer discriminante, Double tarifa) {
        this.id = id;
        this.discriminante = discriminante;
        this.tarifa = tarifa;
    }



    public RegistroServicioDeRentaEntidad getRegistroServicioDeRentaEntidad() {
        return id;
    }

    public void setRegistroServicioDeRentaEntidad(RegistroServicioDeRentaEntidad registroServicioDeRentaEntidad) {
        this.id= registroServicioDeRentaEntidad;
    }

    public Integer getDiscriminante() {
        return discriminante;
    }

    public void setDiscriminante(Integer discriminante) {
        this.discriminante = discriminante;
    }

    public Double getTarifa() {
        return tarifa;
    }

    public void setTarifa(Double tarifa) {
        this.tarifa = tarifa;
    }

    
    



}
