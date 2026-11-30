/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Data.ArchivoCuentaAhorro;
import Model.Cuenta;
import Model.CuentaAhorro;

/**
 *
 * @author luisp
 */
public class CuentaAhorroController {
    
private ArchivoCuentaAhorro archivo;   
    
    
    
    public CuentaAhorroController(){
        archivo = new ArchivoCuentaAhorro();
    }
    
    public boolean insertar(CuentaAhorro cuenta){
        return archivo.registrar(cuenta);
    }
    
    public CuentaAhorro buscar(String numeroCuenta){
        return archivo.buscarPorNumeroCuenta(numeroCuenta);
    }
    
    public CuentaAhorro[] consultarTodos(){
        return archivo.consultarTodos();
    }
    
    public boolean guardar(CuentaAhorro cuenta){
        return archivo.actualizar(cuenta);
    }
    
    public boolean borrar(String numeroCuenta){
        return archivo.eliminar(numeroCuenta);
    }
    
    public boolean existe(String numeroCuenta){
        return archivo.existe(numeroCuenta);
    }
    
    public boolean depurar(){
        return archivo.depurar();
    }

     public CuentaAhorro[] buscarPorCedula(String cedula) {
        return archivo.buscar(cedula);
    }
    
    
    
public boolean depositar(Cuenta cuenta, float monto){
    CuentaAhorro ahorro = (CuentaAhorro) cuenta;
    
    if (ahorro.getEstado() != 'A' || monto <= 0){
        return false;
    }
    
    if(ahorro.deposito(monto)){
        return archivo.actualizar(ahorro);
    }
    
    return false;
    
}


public boolean retirar(Cuenta cuenta, float monto){
    
 CuentaAhorro ahorro = (CuentaAhorro) cuenta;
 
 if(ahorro.getEstado() != 'A' || monto <= 0 || monto > ahorro.getSaldo()){
     return false;
 }
 
if(ahorro.retiro(monto)){
        return archivo.actualizar(ahorro);
    } 
 
 
 return false;
}

public boolean actualizarTaza(Cuenta cuenta, float tasa){
    
    
    CuentaAhorro ahorro = (CuentaAhorro) cuenta;
    
    ahorro.setTasaInteres(tasa);
    
    return archivo.actualizar(ahorro);
}


public boolean asignarInteres(Cuenta cuenta){
    
    
    CuentaAhorro ahorro = (CuentaAhorro) cuenta;
    
    ahorro.calculoIntereses();
    
    return archivo. actualizar(ahorro);
}


public boolean cambiarEstado(Cuenta cuenta, char estado){
    
    if( estado != 'A' && estado != 'I'){
        return false;
    }
    
    CuentaAhorro ahorro = (CuentaAhorro) cuenta;
    
    ahorro.setEstado(estado);
    
    return archivo.actualizar(ahorro);
}




    
}
