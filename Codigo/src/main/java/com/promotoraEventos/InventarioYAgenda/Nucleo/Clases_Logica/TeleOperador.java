package com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica;

public class TeleOperador {
    public Cliente TomarDatosCliente(Cliente datosCliente){
        // LOGICA SOBRE CONDICIONES PARA TOMAR LOS DATOS DEL CLIENTE
        // COMO SI POR EjEMPLO EL CONTACTO ES UN CORREO DEBE TENER .com
        // O UN @ EN ALGUN LUGAR

        return datosCliente;

    }

    public RegistroServicioDeRenta TomarDatosServicioDeRenta(RegistroServicioDeRenta registro){
        // LOGICA SOBRE CONDICIONES PARA TOMAR LOS DATOS DEL SERVICIO
        // DE RENTA, POR EJEMPLO QUE LA FECHA DEL EVENTO NO PUEDE SER DENTRO
        // DE 30 AÑOS Y ASI

        return registro;

    }
}
