/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author User
 */
public class Circulo implements CalcularPerimetro, CalcularArea {
    private double diametro;
    
    // CONSTRUCTORES

    public Circulo() {
    }

    public Circulo(double diametro) {
        this.diametro = diametro;
    }

    public double getDiametro() {
        return diametro;
    }

    public void setDiametro(double diametro) {
        this.diametro = diametro;
    }

    @Override
    public double calculOPerimetro() {
        return diametro *3.1416;

    }

    @Override
    public double calculoArea() {
        double radio = diametro / 2;
        return (radio * radio) * 3.1416;
    }
    
    
}
