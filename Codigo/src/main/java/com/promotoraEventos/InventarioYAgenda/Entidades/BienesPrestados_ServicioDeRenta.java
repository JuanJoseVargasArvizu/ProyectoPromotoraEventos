package com.promotoraEventos.InventarioYAgenda.Entidades;

import com.promotoraEventos.InventarioYAgenda.Entidades.AtributosCompuestos.ID_BienesPrestados_ServicioDeRenta;

import jakarta.persistence.Entity;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

@Entity 
@Table(name = "BIENES_PRESTADOS")
@IdClass(ID_BienesPrestados_ServicioDeRenta.class)
public class BienesPrestados_ServicioDeRenta{
    
    @Id
    @ManyToOne 
    @JoinColumn(name="idRegistro")
    private RegistroServicioDeRentaEntidad id;
    
    @Id
    @ManyToOne 
    @JoinColumn(name = "folio")
    private BienDeAlquilerEntidad folio;

    

    public BienesPrestados_ServicioDeRenta(RegistroServicioDeRentaEntidad id, BienDeAlquilerEntidad folio) {
        this.id = id;
        this.folio = folio;
    }

    public BienesPrestados_ServicioDeRenta(){}

    public RegistroServicioDeRentaEntidad getIdRegistro() {
        return id;
    }

    public void setIdRegistro(RegistroServicioDeRentaEntidad idRegistro) {
        this.id = idRegistro;
    }

    public BienDeAlquilerEntidad getBienDeAlquiler() {
        return folio;
    }

    public void setBienDeAlquiler(BienDeAlquilerEntidad bienDeAlquiler) {
        this.folio = bienDeAlquiler;
    }

    
    
    
    
}
