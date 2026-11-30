package com.promotoraEventos.InventarioYAgenda.Nucleo.Repository;

import java.util.ArrayList;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.BienDeAlquiler;

public interface BienDeAlquiler_Repository {
    public void GuardarBienDeAlquiler(BienDeAlquiler bien);
    public void EliminarBienDeAlquiler(BienDeAlquiler bien);
    public void ActualizarBienDeAlquiler(BienDeAlquiler bien);
    public BienDeAlquiler ObtenerPorId(String folio);
    public ArrayList<BienDeAlquiler> ObtenerTodos();
    public boolean ExistePorId(String folio);
}
