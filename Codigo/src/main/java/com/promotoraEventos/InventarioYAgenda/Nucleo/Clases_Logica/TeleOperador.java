package com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica;

import java.time.LocalDateTime;

public class TeleOperador {
    public boolean ValidarDatosCliente(String nombre, String contacto){
        // LOGICA SOBRE CONDICIONES PARA TOMAR LOS DATOS DEL CLIENTE
        // COMO SI POR EjEMPLO EL CONTACTO ES UN CORREO DEBE TENER .com
        // O UN @ EN ALGUN LUGAR

        return true;

    }

    public boolean ValidarDatosServicioDeRenta(String evento, LocalDateTime inicioEvento, LocalDateTime finalEvento,
        /* */                                LocalDateTime montaje, LocalDateTime desmontaje){
        // LOGICA SOBRE CONDICIONES PARA TOMAR LOS DATOS DEL SERVICIO
        // DE RENTA, POR EJEMPLO QUE LA FECHA DEL EVENTO NO PUEDE SER DENTRO
        // DE 30 AÑOS Y ASI

        return true;

    }
}
