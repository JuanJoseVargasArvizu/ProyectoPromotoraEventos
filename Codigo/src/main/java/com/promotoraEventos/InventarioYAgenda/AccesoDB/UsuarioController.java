package com.promotoraEventos.InventarioYAgenda.AccesoDB;

import java.util.ArrayList;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.promotoraEventos.InventarioYAgenda.Nucleo.AplicacionCasosDeUso.UsuarioService;
import com.promotoraEventos.InventarioYAgenda.Nucleo.Clases_Logica.Usuario;


@Controller 
@RequestMapping(path="/usuario")
public class UsuarioController {
     
    private UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping(path="/agregar")
    public @ResponseBody boolean AgregarUsuario(@RequestParam String nombre,
/* */                                           @RequestParam String contraseña,
/* */                                           @RequestParam String rol){
        usuarioService.AgregarNuevoUsuario(nombre, contraseña, rol);    
        return true;
    }

    @GetMapping(path = "/obtenerTodos")
    public @ResponseBody ArrayList<Usuario> ObtenerUsuarios(){
        return usuarioService.ObtenerTodos();
    } 

    @GetMapping(path = "/obtenerPorNombre")
    public @ResponseBody Usuario ObtenerClientePorNombre(@RequestParam String nombre){
        return usuarioService.ObtenerPorNombre(nombre);
    }

    @DeleteMapping("/eliminarPorNombre")
    public @ResponseBody boolean EliminarUsuarioPorNombre(@RequestParam String nombre){
        usuarioService.EliminarUsuarioPorId(nombre);
        return true;
    }

    @PostMapping(path="/validarUsuario")
    public @ResponseBody boolean validarUsuario(String nombre, String contraseña){
        return usuarioService.ValidarUsuario(nombre, contraseña);
    }

    @GetMapping(path = "/obtenerRolUsuario")
    public @ResponseBody String ObtenerRolUsuario(String nombre){
        return usuarioService.ObtenerRolUsuario(nombre);
    }

}

