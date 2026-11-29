package com.promotoraEventos.InventarioYAgenda.JPA_Repository;

import org.springframework.data.repository.CrudRepository;

import com.promotoraEventos.InventarioYAgenda.Entidades.BienDeAlquilerEntidad;

public interface BienDeAlquiler_JPA_Repository extends CrudRepository<BienDeAlquilerEntidad,String> {
    
}
