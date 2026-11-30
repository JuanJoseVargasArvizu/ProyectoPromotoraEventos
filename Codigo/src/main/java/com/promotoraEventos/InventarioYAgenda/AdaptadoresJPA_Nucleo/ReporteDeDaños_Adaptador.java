package com.promotoraEventos.InventarioYAgenda.AdaptadoresJPA_Nucleo;

import java.time.LocalDate;
import java.util.ArrayList;

import org.springframework.stereotype.Component;

import com.promotoraEventos.InventarioYAgenda.Entidades.BienDeAlquilerEntidad;
import com.promotoraEventos.InventarioYAgenda.Entidades.ReporteDeDañosEntidad;
import com.promotoraEventos.InventarioYAgenda.Entidades.AtributosCompuestos.ID_ReporteDeDaños;
import com.promotoraEventos.InventarioYAgenda.JPA_Repository.BienDeAlquiler_JPA_Repository;
import com.promotoraEventos.InventarioYAgenda.JPA_Repository.ReporteDeDaños_JPA_Repository;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.ReporteDeDaños;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Repository.ReporteDeDaños_Repository;

@Component
public class ReporteDeDaños_Adaptador implements ReporteDeDaños_Repository {
    private ReporteDeDaños_JPA_Repository reporteDeDaños_JPA_Repository;
    private BienDeAlquiler_JPA_Repository bienDeAlquiler_JPA_Repository;

    public ReporteDeDaños_Adaptador(ReporteDeDaños_JPA_Repository reporteDeDaños_JPA_Repository,
            BienDeAlquiler_JPA_Repository bienDeAlquiler_JPA_Repository) {
        this.reporteDeDaños_JPA_Repository = reporteDeDaños_JPA_Repository;
        this.bienDeAlquiler_JPA_Repository = bienDeAlquiler_JPA_Repository;
    }

    @Override
    public void GuardarReporteDeDaños(ReporteDeDaños reporte) {
        
        ReporteDeDañosEntidad reporteEntidad = ConvertirObjetoReporteAEntidad(reporte);

        reporteDeDaños_JPA_Repository.save(reporteEntidad);
    }

    @Override
    public void EliminarReporteDeDaños(ReporteDeDaños reporte) {
        ReporteDeDañosEntidad reporteEntidad = ConvertirObjetoReporteAEntidad(reporte);

        reporteDeDaños_JPA_Repository.delete(reporteEntidad);
    }

    @Override
    public void ActualizarReporteDeDaños(ReporteDeDaños reporte) {
        ReporteDeDañosEntidad reporteEntidad = ConvertirObjetoReporteAEntidad(reporte);

        reporteDeDaños_JPA_Repository.save(reporteEntidad);
    }


    //--------------------------
    // REFACTORIZAR ESTE METODO
    //--------------------------
    @Override
    public ReporteDeDaños ObtenerPorId(int id) {

        Iterable<ReporteDeDañosEntidad> reportesBD = reporteDeDaños_JPA_Repository.findAll();


        String folioID = null;

        for (ReporteDeDañosEntidad reporteDeDañosEntidad : reportesBD) {
            if (reporteDeDañosEntidad.getId() == id) {
                folioID = reporteDeDañosEntidad.getBienDeAlquiler().getFolio();
                break;
            }
        }

        if (folioID == null){
            throw new IllegalArgumentException("El Reporte no existe");
        }

        ID_ReporteDeDaños idEntidad = new ID_ReporteDeDaños(id, folioID);

        ReporteDeDañosEntidad reporteDeDañosEntidad = reporteDeDaños_JPA_Repository.findById(idEntidad)
        .orElseThrow(() -> new RuntimeException("Registro no encontrado con ID: " + id));

        ReporteDeDaños reporteDeDañosObjeto = ConvertirEntidadReporteAObjeto(reporteDeDañosEntidad);
        return reporteDeDañosObjeto;

    }

    @Override
    public ArrayList<ReporteDeDaños> ObtenerTodos() {
        Iterable<ReporteDeDañosEntidad> entidadesReporte = reporteDeDaños_JPA_Repository.findAll();

        ArrayList<ReporteDeDaños> reportesObjetos = new ArrayList<>();

        for (ReporteDeDañosEntidad entidadReporte : entidadesReporte) {
            
            reportesObjetos.add(ConvertirEntidadReporteAObjeto(entidadReporte));

        }

        return reportesObjetos;
    }

    @Override
    public boolean ExistePorId(int id) {

        Iterable<ReporteDeDañosEntidad> reportesBD = reporteDeDaños_JPA_Repository.findAll();

        for (ReporteDeDañosEntidad reporteDeDañosEntidad : reportesBD) {
            if (reporteDeDañosEntidad.getId() == id) {
                
                return true;
            }
        }

        return false;

    }

    private ReporteDeDañosEntidad ConvertirObjetoReporteAEntidad(ReporteDeDaños reporte) {

        BienDeAlquilerEntidad bienDeAlquiler = bienDeAlquiler_JPA_Repository.findById(reporte.getFolioBienDañado())
                .orElseThrow(
                        () -> new RuntimeException("Registro no encontrado con ID: " + reporte.getFolioBienDañado()));

        Integer id = reporte.getId();
        String descripcion = reporte.getDescripcion();
        String evento = reporte.getNombreEvento();
        LocalDate fecha = reporte.getFecha();

        ReporteDeDañosEntidad entidadConvertida = new ReporteDeDañosEntidad(id, bienDeAlquiler, fecha, descripcion,evento);
        return entidadConvertida;
    }

    private ReporteDeDaños ConvertirEntidadReporteAObjeto(ReporteDeDañosEntidad entidad) {
        int id = entidad.getId();
        String folio = entidad.getBienDeAlquiler().getFolio();
        String descripcion = entidad.getDescripcion();
        LocalDate fecha = entidad.getFecha();
        String evento = entidad.getEvento();

        ReporteDeDaños reporteConvertido = new ReporteDeDaños(id, fecha, folio, descripcion, evento);
        return reporteConvertido;
    }

}
