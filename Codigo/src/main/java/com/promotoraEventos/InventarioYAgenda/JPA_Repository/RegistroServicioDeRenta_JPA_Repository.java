package com.promotoraEventos.InventarioYAgenda.JPA_Repository;

import org.springframework.data.repository.CrudRepository;

import com.promotoraEventos.InventarioYAgenda.Entidades.RegistroServicioDeRentaEntidad;

public interface RegistroServicioDeRenta_JPA_Repository extends CrudRepository<RegistroServicioDeRentaEntidad,Integer> {
    
}
