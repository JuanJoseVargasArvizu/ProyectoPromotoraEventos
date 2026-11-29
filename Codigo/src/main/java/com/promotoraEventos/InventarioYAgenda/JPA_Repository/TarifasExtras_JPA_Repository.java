package com.promotoraEventos.InventarioYAgenda.JPA_Repository;

import org.springframework.data.repository.CrudRepository;
import com.promotoraEventos.InventarioYAgenda.Entidades.TarifasExtras;
import com.promotoraEventos.InventarioYAgenda.Entidades.AtributosCompuestos.ID_TarifasExtras;

public interface TarifasExtras_JPA_Repository extends CrudRepository<TarifasExtras,ID_TarifasExtras> {
    
}
