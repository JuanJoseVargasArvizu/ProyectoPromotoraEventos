package com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.BienDeAlquiler;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.GestorInventario;

public class BienDeAlquilerService {

    private GestorInventario gestorInventario;

    public BienDeAlquiler RegistrarNuevoBienDeAlquiler(String modelo, int clasificacion, double precioDeRentaPorDia){

        BienDeAlquiler nuevoBien =  gestorInventario.RegistrarNuevoBienDeAlquiler(modelo,clasificacion,precioDeRentaPorDia);

        return nuevoBien;
    }

    public BienDeAlquiler ActualizarBienDeAlquiler(BienDeAlquiler bienActualizadnose,String modelo, int clasificacion, double precioDeRentaPorDia){

        gestorInventario.ActualizarBienDeAlquiler(bienActualizadnose, modelo, clasificacion, precioDeRentaPorDia, clasificacion);
        return bienActualizadnose;
    }

    public boolean EliminarBienDeAlquiler(BienDeAlquiler bienSiendoEliminado){
        
        if(gestorInventario.EliminarBienDeAlquiler(bienSiendoEliminado)){
            return true;
        }else{
            return false;
        }
    }

    

}
