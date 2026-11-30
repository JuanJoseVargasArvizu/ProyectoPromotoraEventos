package com.promotoraEventos.InventarioYAgenda.Nucleo.Repository;

import java.util.ArrayList;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.ReporteDeDaños;

public interface ReporteDeDaños_Repository {
    public void GuardarReporteDeDaños(ReporteDeDaños reporte);
    public void EliminarReporteDeDaños(ReporteDeDaños reporte);
    public void ActualizarReporteDeDaños(ReporteDeDaños reporte);
    public ReporteDeDaños ObtenerPorId(int id);
    public ArrayList<ReporteDeDaños> ObtenerTodos();
    public boolean ExistePorId(int id);
}
