package com.promotoraEventos.InventarioYAgenda.JPA_Repository;

import org.springframework.data.repository.CrudRepository;
import com.promotoraEventos.InventarioYAgenda.Entidades.ClienteEntidad;

public interface Cliente_JPA_Repository extends CrudRepository<ClienteEntidad,Integer> {
    
}
