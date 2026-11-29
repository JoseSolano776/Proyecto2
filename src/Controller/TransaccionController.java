/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//package Controller;

//import Data.ArchivoTransaccion;
//import Model.CuentaAhorro;
//import Model.Transaccion;
//import java.util.Date;
//
///**
// *
// * @author luisp
// */
//public class TransaccionController {
//    
//     private ArchivoTransaccion archivo;
//    
//    public TransaccionController() {
//        archivo = new ArchivoTransaccion();
//    }
//    
//    public boolean registrarTransaccion(float monto, char tipo, CuentaAhorro cuenta){
//      
//       if (cuenta == null || monto <= 0){
//           return false;
//       }
//        
//        if ( tipo != 'D' && tipo != 'R'){
//        return false;
//        }
//        
//        if (cuenta.getEstado() != 'A'){
//            return false;
//        }
//        
//        if(tipo == 'R' && monto > cuenta.getSaldo()){
//            return false;
//           
//        }
//        
//        Transaccion transaccion = new Transaccion(monto,tipo,new Date(),cuenta);
//            
//          
//          
//          return archivo.registrar(transaccion);
//        }
//        
//        
//      public Transaccion buscarTransaccion(String idTrasaccion){
//        
//         return archivo.buscar(idTrasaccion);
//      }
//      
//      public boolean existeTrasaccion(String idTransaccion){
//          
//          return archivo.existe(idTransaccion);
//      }
//    
//      public  Transaccion[] consultarPorCuenta(String numeroCuenta){
//          
//          return archivo.consultarPorCuenta(numeroCuenta);
//      }
//    
//      
//      public Transaccion[] consultarPorFecha(String numeroCuenta,Date fechaInicio, Date fechafin){
//       return archivo.consultarPorFecha(numeroCuenta, fechaInicio, fechafin);
//      }
//      
//      public boolean eliminarTrasaccion(String idTransaccion){
//          return archivo.eliminar(idTransaccion);
//      }  
//      
//      public boolean EliminarPorCuenta(String numeroCuenta){
//          
//          return archivo.eliminarPorCuenta(numeroCuenta);
//      }
//    
//    
//        
//        
//    }
    
    

