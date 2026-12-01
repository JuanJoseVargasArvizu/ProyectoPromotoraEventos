package com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso;

import java.time.LocalDate;
import java.util.ArrayList;

import org.springframework.stereotype.Component;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.GestorInventario;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.GestorReportesDeDaños;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.ReporteDeDaños;

@Component 
public class ReporteDeDañosService {
    
    private GestorReportesDeDaños gestorReportesDeDaños;
    private GestorInventario gestorInventario;

    public ReporteDeDañosService(GestorReportesDeDaños gestorReportesDeDaños, GestorInventario gestorInventario) {
        this.gestorReportesDeDaños = gestorReportesDeDaños;
        this.gestorInventario = gestorInventario;
    }

    public void CrearNuevoReporteDeDaños(int id, String folioBienDañado, String descripcion, LocalDate fecha, String nombreEvento){
        gestorReportesDeDaños.CrearNuevoReporteDeDaños(id, folioBienDañado, descripcion, fecha, nombreEvento);
        gestorInventario.EstablecerComoDañado(folioBienDañado);
    }

    public ReporteDeDaños ObtenerPorId(int id){
        return gestorReportesDeDaños.ObtenerPorId(id);
    }

    public ArrayList<ReporteDeDaños> ObtenerTodos(){
        return gestorReportesDeDaños.ObtenerTodos();
    }

    public void EliminarReporte(int id){
        gestorReportesDeDaños.EliminarReporteDeDaños(id);
    }

    public void ActualizarReporte(int id, String folioBienDañado, String descripcion, LocalDate fecha, String nombreEvento){
        gestorReportesDeDaños.ActualizarReporteDeDaños(id, folioBienDañado, descripcion, fecha, nombreEvento);
    }

}
