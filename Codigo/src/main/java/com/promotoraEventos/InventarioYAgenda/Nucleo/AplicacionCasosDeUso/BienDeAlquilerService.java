package com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso;

import java.util.ArrayList;

import org.springframework.stereotype.Component;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.BienDeAlquiler;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.GestorInventario;

@Component 
public class BienDeAlquilerService {

    private GestorInventario gestorInventario;

    

    public BienDeAlquilerService(GestorInventario gestorInventario) {
        this.gestorInventario = gestorInventario;
    }

    public void RegistrarNuevoBienDeAlquiler(String modelo, int clasificacion, double precioDeRentaPorDia){
        gestorInventario.RegistrarNuevoBienDeAlquiler(modelo,clasificacion,precioDeRentaPorDia);
    }

    public void ActualizarBienDeAlquiler(String folio,String modelo, int clasificacion, double precioDeRentaPorDia){

        gestorInventario.ActualizarBienDeAlquiler(folio, modelo, clasificacion, precioDeRentaPorDia);
        
    }

    public void EliminarBienDeAlquiler(String folio){
        gestorInventario.EliminarBienDeAlquiler(folio);
    }

    public ArrayList<BienDeAlquiler> ObtenerTodos(){
        return gestorInventario.ObtenerTodos();
    }

    public BienDeAlquiler ObtenerBienPorId(String folio){
        return gestorInventario.ObtenerPorId(folio);
    }
    

}
