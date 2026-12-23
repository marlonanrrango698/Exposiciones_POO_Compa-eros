/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author User
 */
public class Clinica {
    private String nombreDoctor;
    
    private static int turnosTotales = 0;

    public Clinica() {
    }

    public Clinica(String nombreDoctor) {
        this.nombreDoctor = nombreDoctor;
    }

    public String getNombreDoctor() {
        return nombreDoctor;
    }

    public void setNombreDoctor(String nombreDoctor) {
        this.nombreDoctor = nombreDoctor;
    }

    public static int getTurnosTotales() {
        return turnosTotales;
    }

    public static void setTurnosTotales(int turnosTotales) {
        Clinica.turnosTotales = turnosTotales;
    }
    
    public static void registrarTurno(){
        turnosTotales ++;
    }
}
