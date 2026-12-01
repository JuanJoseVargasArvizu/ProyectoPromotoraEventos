package com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica;

import java.util.ArrayList;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Repository.BienDeAlquiler_Repository;

public class GestorInventario {
    
    private BienDeAlquiler_Repository bienDeAlquiler_Repository;

    

    public GestorInventario(BienDeAlquiler_Repository bienDeAlquiler_Repository) {
        this.bienDeAlquiler_Repository = bienDeAlquiler_Repository;
    }

    public void RegistrarNuevoBienDeAlquiler(String modelo, int clasificacion, double precioRentaPorDia){
        
        ValidarClasificacion(clasificacion);
        ValidarPrecioDeRenta(precioRentaPorDia);

        BienDeAlquiler nuevoBien = new BienDeAlquiler();
        nuevoBien.setModelo(modelo);
        nuevoBien.setClasificacion(clasificacion);
        nuevoBien.setPrecioRentaPorDia(precioRentaPorDia);
        
        nuevoBien.setEstado(0);

        bienDeAlquiler_Repository.GuardarBienDeAlquiler(nuevoBien);

    }

    public void ActualizarBienDeAlquiler(String folio, String modelo, int clasificacion,
/* */                                               double precioRentaPorDia){

        if (!bienDeAlquiler_Repository.ExistePorId(folio)) {
            throw new IllegalArgumentException("El bien no existe");
        }

        BienDeAlquiler bienActualizandose = bienDeAlquiler_Repository.ObtenerPorId(folio);

        ValidarClasificacion(clasificacion);
        ValidarPrecioDeRenta(precioRentaPorDia);

        bienActualizandose.setClasificacion(clasificacion);
        bienActualizandose.setModelo(modelo);
        bienActualizandose.setPrecioRentaPorDia(precioRentaPorDia);

        bienDeAlquiler_Repository.GuardarBienDeAlquiler(bienActualizandose);
    }

    public void EliminarBienDeAlquiler(String folio){

        if (!bienDeAlquiler_Repository.ExistePorId(folio)) {
            throw new IllegalArgumentException("El bien no existe");
        }

        BienDeAlquiler bienSiendoEliminado = bienDeAlquiler_Repository.ObtenerPorId(folio);

        if(bienSiendoEliminado.getEstado() == 2){
            throw new IllegalArgumentException("El bien esta ocuado");
        }

        bienDeAlquiler_Repository.EliminarBienDeAlquiler(bienSiendoEliminado);

    }

    public ArrayList<BienDeAlquiler> ObtenerTodos(){
        return bienDeAlquiler_Repository.ObtenerTodos();
    }

    public BienDeAlquiler ObtenerPorId(String folio){
        return bienDeAlquiler_Repository.ObtenerPorId(folio);
    }

    public void EstablecerComoDañado(String folio){
        BienDeAlquiler bienDeAlquilerDañado = bienDeAlquiler_Repository.ObtenerPorId(folio);
        bienDeAlquilerDañado.setEstado(3);
        bienDeAlquiler_Repository.GuardarBienDeAlquiler(bienDeAlquilerDañado);
    }

    private boolean ValidarClasificacion(int clasificacion){
        if (!(clasificacion == 1) && !(clasificacion == 2) && !(clasificacion == 3) && !(clasificacion == 4) ) {
            throw new IllegalArgumentException("Categoria no valida");
        }

        return true;

    }

    private boolean ValidarPrecioDeRenta(double precioRentaPorDia){
        if( precioRentaPorDia < 0){
            throw new IllegalArgumentException("Precio no valido");
        }

        return true;

    }


}
