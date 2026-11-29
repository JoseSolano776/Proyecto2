/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Data.ArchivoCliente;

import Model.Cliente;

/**
 *
 * @author luisp
 */
public class ClienteController {
    
      private ArchivoCliente archivo;
    
    
    public ClienteController(){
        archivo  = new ArchivoCliente();
    }
    
    public boolean registrarCliente(String cedula, String nombre, String direccion){
        
      Cliente cliente = new Cliente (cedula, nombre, direccion);
              
    return archivo.registrar(cliente);
              
    }
    
    
   public Cliente buscarCliente(String cedula){
       
       return archivo.buscar(cedula);
   }
   
   public Cliente[] consultarTodos(){
       return archivo.consultarTodos();
   }
   
   
   public boolean actualizarCliente(Cliente cliente){
       return archivo.actualizar(cliente);
   }
   
   public boolean eliminarCliente(String cedula){
       return archivo.eliminar(cedula);
       
   }
    
   public boolean ExisteCliente(String cedula){
       return archivo.existe(cedula);
   }
   
   public boolean depurar(){
       return archivo.depurar();
   }
    
}
