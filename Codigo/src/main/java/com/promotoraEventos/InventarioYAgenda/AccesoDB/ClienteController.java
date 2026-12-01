package com.promotoraEventos.InventarioYAgenda.AccesoDB;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso.ClienteService;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.Cliente;

@Controller 
@RequestMapping(path="/cliente") 
public class ClienteController {
    
    private ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping(path="/agregar")
    public @ResponseBody Cliente AgregarCliente(@RequestParam String nombre,
/* */                                           @RequestParam String contacto,
/* */                                           @RequestParam double descuentoEnDecimales,
/* */                                           @RequestParam int tipo){
    
        return clienteService.CrearNuevoCliente(nombre, contacto, descuentoEnDecimales, tipo);

    }

    @GetMapping(path="/obtenerTodos")
    public @ResponseBody ArrayList<Cliente> ObtenerClientes(){
        
        return clienteService.ObtenerTodos();

        
    } 

    @GetMapping(path="/obtenerPorId")
    public @ResponseBody Cliente ObtenerClientePorId(@RequestParam Integer id){
        return clienteService.ObtenerClientePorId(id);
    }

    @DeleteMapping (path="/eliminarPorId")
    public @ResponseBody boolean eliminarClientePorId(@RequestParam Integer id){
        clienteService.EliminarClientePorId(id);
        return true; 
    }

}
