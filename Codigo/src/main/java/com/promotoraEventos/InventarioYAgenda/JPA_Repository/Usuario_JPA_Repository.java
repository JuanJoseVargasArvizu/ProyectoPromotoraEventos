package com.promotoraEventos.InventarioYAgenda.JPA_Repository;

import org.springframework.data.repository.CrudRepository;
import com.promotoraEventos.InventarioYAgenda.Entidades.UsuarioEntidad;

public interface Usuario_JPA_Repository extends CrudRepository<UsuarioEntidad,String> {
    
}
