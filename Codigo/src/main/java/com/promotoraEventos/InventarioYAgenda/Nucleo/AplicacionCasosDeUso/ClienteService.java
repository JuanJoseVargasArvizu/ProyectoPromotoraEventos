package com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso;

import java.util.ArrayList;

import org.springframework.stereotype.Component;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.Cliente;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.GestorClientes;

@Component 
public class ClienteService{
    
    private GestorClientes gestorClientes;
    

    public void CrearNuevoCliente(String nombre, String contacto, double descuentoEnDecimales, int clasificacion){
        gestorClientes.RegistrarNuevoCliente(nombre, contacto, descuentoEnDecimales, clasificacion);    
    }

    public void ActualizarCliente(int clienteActualizandose, String nombre, String contacto, double descuentoEnDecimales){
        gestorClientes.ActualizarDatosCliente(clienteActualizandose, nombre, contacto, descuentoEnDecimales);
    }

    public void EliminarClientePorId(int clienteEliminandose){
        gestorClientes.EliminarCliente(clienteEliminandose);
    }

    public ArrayList<Cliente> ObtenerTodos(){
        return gestorClientes.ObtenerTodos();
    }

    public Cliente ObtenerClientePorId(int id){
        return gestorClientes.ObtenerClientePorId(id);
    }

}
