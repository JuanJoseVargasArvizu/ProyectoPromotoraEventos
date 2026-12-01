package com.promotoraEventos.InventarioYAgenda.AccesoDB;

import java.util.ArrayList;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;


import com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso.BienDeAlquilerService;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.BienDeAlquiler;

@Controller
@RequestMapping(path = "/bienDeAlquiler") 
public class BienDeAlquilerController  {
    
    private BienDeAlquilerService bienDeAlquilerService;

    

    public BienDeAlquilerController(BienDeAlquilerService bienDeAlquilerService) {
        this.bienDeAlquilerService = bienDeAlquilerService;
    }

    @PostMapping(path="/agregar")
    public @ResponseBody boolean AgregarBienDeAlquiler(
/* */                                           @RequestParam String modelo,
/* */                                           @RequestParam Integer clasificacion,
/* */                                           @RequestParam Double precioRentaPorDia){
        
        bienDeAlquilerService.RegistrarNuevoBienDeAlquiler(modelo, clasificacion, precioRentaPorDia);
        return true;
    }

    @PostMapping(path="/actualizar")
    public @ResponseBody boolean AgregarBienDeAlquiler(@RequestParam  String folio,
/* */                                           @RequestParam String modelo,
/* */                                           @RequestParam Integer clasificacion,
/* */                                           @RequestParam Double precioRentaPorDia){
        
        bienDeAlquilerService.ActualizarBienDeAlquiler(folio, modelo, clasificacion, precioRentaPorDia);
        return true;
    }

    @DeleteMapping(path="/eliminarPorFolio")
    public @ResponseBody boolean AgregarBienDeAlquiler(@RequestParam String folio){
        
        bienDeAlquilerService.EliminarBienDeAlquiler(folio);
        return true;
    }

    @GetMapping(path="/obtenerTodos")
    public @ResponseBody ArrayList<BienDeAlquiler> ObtenerBienes(){
        return bienDeAlquilerService.ObtenerTodos();
    } 

    @GetMapping(path="/obtenerPorId")
    public @ResponseBody BienDeAlquiler ObtenerBienPorId(@RequestParam String folio){
        return bienDeAlquilerService.ObtenerBienPorId(folio);
    }

}
