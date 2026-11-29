package com.promotoraEventos.InventarioYAgenda.Nucleo.Repository;

import java.util.ArrayList;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.RegistroServicioDeRenta;

public interface RegistroServicioDeRenta_Repository {
    public void GuardarRegistroServicioDeRenta(RegistroServicioDeRenta registro);
    public void EliminarRegistroServicioDeRenta(RegistroServicioDeRenta registro);
    public void ActualizarRegistroServicioDeRenta(RegistroServicioDeRenta registro);
    public RegistroServicioDeRenta ObtenerPorId(int id);
    public ArrayList<RegistroServicioDeRenta> ObtenerTodos();
    public boolean ExistePorId(int id);

}
