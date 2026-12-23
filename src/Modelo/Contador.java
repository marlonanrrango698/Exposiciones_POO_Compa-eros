/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author User
 */
public class Contador {
    private static int totalInstancias = 0; // Atributo estatico

    public Contador() {
        totalInstancias ++ ; // Agragamos el atributo estatico en el constructor para que cada vez que se cree un objeto nuevo se cuente en totalInstancias
    }

    public static int getTotalInstancias() {
        return totalInstancias;  // El Get es el metodo estatico ya que nos permitira consultar el valor de totalInstancias
    }    
}
