package com.promotoraEventos.InventarioYAgenda.AccesoDB;

import java.time.LocalDateTime;
import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;


import com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso.RegistroServicioDeRentaService;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.RegistroServicioDeRenta;

@Controller 
@RequestMapping("/registroRenta")
public class RegistroDeRentaController {
    
    private RegistroServicioDeRentaService registroServicioDeRentaService;
    
    

    public RegistroDeRentaController(RegistroServicioDeRentaService registroServicioDeRentaService) {
        this.registroServicioDeRentaService = registroServicioDeRentaService;
    }

    

    @PostMapping(path="/agregar")
    public @ResponseBody void AgregarRegistro(
/* */                                           @RequestParam Integer clienteId,
/* */                                           @RequestParam String nombreEvento,
/* */                                           @RequestParam LocalDateTime inicioEvento,
/* */                                           @RequestParam LocalDateTime finalEvento,
/* */                                           @RequestParam LocalDateTime montaje,
/* */                                           @RequestParam LocalDateTime desmontaje){

        registroServicioDeRentaService.RegistrarNuevoServicio(clienteId, nombreEvento, inicioEvento, finalEvento, montaje, desmontaje);
    }

    @GetMapping(path="/obtenerTodos")
    public @ResponseBody ArrayList<RegistroServicioDeRenta> ObtenerRegistros(){
        return registroServicioDeRentaService.ObtenerTodosLosRegistros();
    } 

    @GetMapping(path="/obtenerPorId")
    public @ResponseBody RegistroServicioDeRenta ObtenerRegistroPorId(@RequestParam Integer id){
        return registroServicioDeRentaService.ObtenerPorID(id);
    }

    @PostMapping(path="/agregarTarifaExtra")
    public @ResponseBody void AgregarTarifaExtra(@RequestParam Integer idRegistro, @RequestParam Double tarifa){

        registroServicioDeRentaService.AgregarTarifaExtra(idRegistro, tarifa);

    }

    @DeleteMapping(path="/eliminarTarifaExtra")
    public @ResponseBody void EliminarTarifaExtra(@RequestParam Integer idRegistro, @RequestParam Double tarifa){

        registroServicioDeRentaService.EliminarTarifaExtra(idRegistro, tarifa);

    }

    @PostMapping(path = "/agregarBienPrestado")
    public @ResponseBody void AgregarBienPrestadoPorFolio(@RequestParam Integer idRegistro,@RequestParam String folio){
        registroServicioDeRentaService.AgregarNuevoBienPrestado(idRegistro, folio);
    }

    @DeleteMapping(path = "/eliminarBienPrestado")
    public @ResponseBody void EliminarBienPrestadoPorFolio(@RequestParam Integer idRegistro,@RequestParam String folio){
        registroServicioDeRentaService.EliminarBienPrestado(idRegistro, folio);
    }

}
