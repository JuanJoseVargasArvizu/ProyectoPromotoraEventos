package com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica;



public class GestorInventario {
    public BienDeAlquiler RegistrarNuevoBienDeAlquiler(String modelo, int clasificacion, double precioRentaPorDia){
        
        ValidarClasificacion(clasificacion);
        ValidarPrecioDeRenta(precioRentaPorDia);

        BienDeAlquiler nuevoBien = new BienDeAlquiler();
        nuevoBien.setModelo(modelo);
        nuevoBien.setClasificacion(clasificacion);
        nuevoBien.setPrecioRentaPorDia(precioRentaPorDia);
        
        nuevoBien.setEstado(0);

        return nuevoBien;

    }

    public BienDeAlquiler ActualizarBienDeAlquiler(BienDeAlquiler bienActualizandose, String modelo, int clasificacion,
/* */                                               double precioRentaPorDia, int estado){


        ValidarClasificacion(clasificacion);
        ValidarPrecioDeRenta(precioRentaPorDia);

        bienActualizandose.setClasificacion(clasificacion);
        bienActualizandose.setEstado(estado);
        bienActualizandose.setModelo(modelo);
        bienActualizandose.setPrecioRentaPorDia(precioRentaPorDia);

        return bienActualizandose;
    }

    public boolean EliminarBienDeAlquiler(BienDeAlquiler bienSiendoEliminado){
        
        if(bienSiendoEliminado.getEstado() == 2){
            throw new IllegalArgumentException("El bien esta ocuado");
        }

        return true;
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
