package com.promotoraEventos.InventarioYAgenda.Nucleo.Repository;

import java.util.ArrayList;

import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.Cliente;


public interface Cliente_Repository{
    public Cliente GuardarCliente(Cliente cliente);
    public void EliminarCliente(Cliente cliente);
    public Cliente ActualizarCliente(Cliente cliente);
    public Cliente ObtenerPorId(int id);
    public ArrayList<Cliente> ObtenerTodos();
    public boolean ExistePorId(int id);
}
