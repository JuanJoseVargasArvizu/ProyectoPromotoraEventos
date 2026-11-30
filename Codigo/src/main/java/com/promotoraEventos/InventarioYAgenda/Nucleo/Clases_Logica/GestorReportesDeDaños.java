package com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica;

import java.time.LocalDate;
import java.util.ArrayList;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Repository.ReporteDeDaños_Repository;

public class GestorReportesDeDaños {
    private ReporteDeDaños_Repository reporteDeDaños_Repository;

    public GestorReportesDeDaños(ReporteDeDaños_Repository reporteDeDaños_Repository) {
        this.reporteDeDaños_Repository = reporteDeDaños_Repository;
    }

    public void CrearNuevoReporteDeDaños(int id, String folioBienDañado, String descripcion, LocalDate fecha, String nombreEvento ){
        ReporteDeDaños nuevoReporte = new ReporteDeDaños(id, fecha, folioBienDañado, descripcion, nombreEvento);
        reporteDeDaños_Repository.GuardarReporteDeDaños(nuevoReporte);
    }

    public void EliminarReporteDeDaños(int id){

        if (!reporteDeDaños_Repository.ExistePorId(id)) {
            throw new IllegalArgumentException("No existe el reporte");
        }

        ReporteDeDaños reporteObetnido = reporteDeDaños_Repository.ObtenerPorId(id);
        reporteDeDaños_Repository.EliminarReporteDeDaños(reporteObetnido);
    }

    public void ActualizarReporteDeDaños(int id, String folioBienDañado, String descripcion, LocalDate fecha, String nombreEvento){

        ReporteDeDaños reporte = new ReporteDeDaños(id, fecha, folioBienDañado, descripcion, nombreEvento);
        reporteDeDaños_Repository.GuardarReporteDeDaños(reporte);
    }

    public ArrayList<ReporteDeDaños> ObtenerTodos(){
        return reporteDeDaños_Repository.ObtenerTodos();
    }

    public ReporteDeDaños ObtenerPorId(int id){
        return reporteDeDaños_Repository.ObtenerPorId(id);
    }
    

}
