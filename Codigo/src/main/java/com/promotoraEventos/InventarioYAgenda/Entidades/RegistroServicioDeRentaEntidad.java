package com.promotoraEventos.InventarioYAgenda.Entidades;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import jakarta.persistence.Table;

@Entity 
@Table(name = "REGISTRO_SERVICIO")
public class RegistroServicioDeRentaEntidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne 
    @JoinColumn(name= "idCliente")
    private ClienteEntidad cliente;
    
    private String evento;
    private LocalDateTime inicioEvento;
    private LocalDateTime finalEvento;
    private LocalDateTime montaje;
    private LocalDateTime desmontaje;
    private Double tarifaOperativa;
    private Integer estado;

    public RegistroServicioDeRentaEntidad(){
    }

    

    public RegistroServicioDeRentaEntidad(Integer id, ClienteEntidad cliente, String evento, LocalDateTime inicioEvento,
            LocalDateTime finalEvento, LocalDateTime montaje, LocalDateTime desmontaje, Double tarifaOperativa,
            Integer estado) {
        this.id = id;
        this.cliente = cliente;
        this.evento = evento;
        this.inicioEvento = inicioEvento;
        this.finalEvento = finalEvento;
        this.montaje = montaje;
        this.desmontaje = desmontaje;
        this.tarifaOperativa = tarifaOperativa;
        this.estado = estado;
    }



    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public ClienteEntidad getCliente() {
        return cliente;
    }

    public void setCliente(ClienteEntidad cliente) {
        this.cliente = cliente;
    }

    public String getEvento() {
        return evento;
    }

    public void setEvento(String evento) {
        this.evento = evento;
    }

    public LocalDateTime getInicioEvento() {
        return inicioEvento;
    }

    public void setInicioEvento(LocalDateTime inicioEvento) {
        this.inicioEvento = inicioEvento;
    }

    public LocalDateTime getMontaje() {
        return montaje;
    }

    public void setMontaje(LocalDateTime montaje) {
        this.montaje = montaje;
    }

    public LocalDateTime getDesmontaje() {
        return desmontaje;
    }

    public void setDesmontaje(LocalDateTime desmontaje) {
        this.desmontaje = desmontaje;
    }

    public Double getTarifaOperativa() {
        return tarifaOperativa;
    }

    public void setTarifaOperativa(Double tarifaOperativa) {
        this.tarifaOperativa = tarifaOperativa;
    }



    public LocalDateTime getFinalEvento() {
        return finalEvento;
    }



    public void setFinalEvento(LocalDateTime finalEvento) {
        this.finalEvento = finalEvento;
    }



    public Integer getEstado() {
        return estado;
    }



    public void setEstado(Integer estado) {
        this.estado = estado;
    }

    
    

}
