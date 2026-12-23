/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author User
 */
public class Conversor {
    
    public static double convertir(double celsius){
        return (celsius * 9.0 / 5.0 ) + 32.0;
    }
    
    
    public static double convertir(double metros, String unidadDestino){
        if ("km".equalsIgnoreCase(unidadDestino) || "Kilometros".equalsIgnoreCase(unidadDestino)){
            return metros / 1000.0;
        } {
        System.out.println("Distancia Incorrecta: " + unidadDestino); 
        return 0;
    }
    }   
}
