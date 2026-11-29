package com.promotoraEventos.InventarioYAgenda.JPA_Repository;

import org.springframework.data.repository.CrudRepository;

import com.promotoraEventos.InventarioYAgenda.Entidades.ReporteDeDañosEntidad;
import com.promotoraEventos.InventarioYAgenda.Entidades.AtributosCompuestos.ID_ReporteDeDaños;

public interface ReporteDeDaños_JPA_Repository extends CrudRepository<ReporteDeDañosEntidad,ID_ReporteDeDaños> {
    
}
