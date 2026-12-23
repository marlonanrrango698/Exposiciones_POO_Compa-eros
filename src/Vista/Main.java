/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import Modelo.Circulo;
import Modelo.Clinica;
import Modelo.Contador;
import Modelo.Conversor;
import Modelo.Pedido;
import Modelo.Rombo;

/**
 *
 * @author User
 */
public class Main {
    public static void main(String[] args) {
       /* Circulo cir = new Circulo(10);
        Rombo rom = new Rombo(9, 5, 4);
        
        System.out.println("RESULTADOS CIRCULO");
        System.out.println("El Diametro es: " + cir.getDiametro());
        System.out.println("El Perimetro es: " + cir.calculOPerimetro());
        System.out.println("El Area es: " + cir.calculoArea());
        
        System.out.println("");
        System.out.println("=================================================");
        System.out.println("RESULTADOS ROMBO");
        System.out.println("El Perimetro es: " + rom.calculOPerimetro());
        System.out.println("El Area es: " + rom.calculoArea());
        */
       
      /*  Clinica doc1 = new Clinica();
        doc1.setNombreDoctor("Dra. Ana");
        
        Clinica doc2 = new Clinica();
        doc2.setNombreDoctor("Dr. Juan");
        
        Clinica.registrarTurno();
        Clinica.registrarTurno();
        Clinica.registrarTurno();
        Clinica.registrarTurno();
        Clinica.registrarTurno();
        
        System.out.println("Turnos Totales en la Clinica: " + Clinica.getTurnosTotales());
        */
      
       /* Contador c1 = new Contador();
        Contador c2 = new Contador();
        Contador c3 = new Contador();
        
        System.out.println("Total de instancias creadas: " + Contador.getTotalInstancias());
      */
      
       /*double temp = Conversor.convertir(18.5);
       
       double distan = Conversor.convertir(1250.5," Kilometros");
       
        System.out.println("La conversion a °F es: " + temp); 
       System.out.println("La conversion a Km es: " + distan);
       */
       
        Pedido pedid = new Pedido(100.0);
        
        double totalEstandar = Pedido.CalculadoraImpuestos.calcularTotal(pedid.getSubtotal());
        
        double totalEspecial = Pedido.CalculadoraImpuestos.calcularTotal(pedid.getSubtotal(), 0.12);
        
        System.out.println("Total con IVA 15%: " + totalEstandar);
        System.out.println("Total con IVA 12%: " + totalEspecial);
    }
}
