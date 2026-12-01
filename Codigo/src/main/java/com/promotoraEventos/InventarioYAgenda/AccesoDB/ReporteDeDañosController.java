package com.promotoraEventos.InventarioYAgenda.AccesoDB;

import java.time.LocalDate;
import java.util.ArrayList;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;


import com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso.ReporteDeDañosService;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.ReporteDeDaños;

@Controller 
@RequestMapping(path = "/reporteDeDaños")
public class ReporteDeDañosController {
    
    private ReporteDeDañosService reporteDeDañosService;

    public ReporteDeDañosController(ReporteDeDañosService reporteDeDañosService) {
        this.reporteDeDañosService = reporteDeDañosService;
    }

    @PostMapping(path="/agregar")
    public @ResponseBody boolean AgregarReporte(
/* */                                           @RequestParam Integer id,
/* */                                           @RequestParam String folioBien,
/* */                                           @RequestParam String evento,
/* */                                           @RequestParam LocalDate Fecha,
/* */                                           @RequestParam String descripcion){

       reporteDeDañosService.CrearNuevoReporteDeDaños(id, folioBien, descripcion, Fecha, evento);
        return true;
    }

    @PostMapping(path = "/actualizar")
    public @ResponseBody boolean ActualizarReporte(@RequestParam Integer id,
/* */                                           @RequestParam String folioBien,
/* */                                           @RequestParam String evento,
/* */                                           @RequestParam LocalDate Fecha,
/* */                                           @RequestParam String descripcion){
        reporteDeDañosService.ActualizarReporte(id, folioBien, descripcion, Fecha, evento);
        return true;
    } 

    @GetMapping(path="/obtenerTodos")
    public @ResponseBody ArrayList<ReporteDeDaños> ObtenerReportes(){
        return reporteDeDañosService.ObtenerTodos();
    } 

    @GetMapping(path="/obtenerPorId")
    public @ResponseBody ReporteDeDaños ObtenerReportePorId(@RequestParam Integer id){

        return reporteDeDañosService.ObtenerPorId(id);
        
    }


}
