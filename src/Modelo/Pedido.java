/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author User
 */
public class Pedido {

    private double subtotal;

    public Pedido() {
    }

    public Pedido(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double calcularTotalConIva() {
        return CalculadoraImpuestos.calcularTotal(subtotal);
    }

    public double calcularTotalConIva(double porcentajeIva) {
        return CalculadoraImpuestos.calcularTotal(subtotal, porcentajeIva);
    }

    public static class CalculadoraImpuestos {

        public static double iva_Ecuador = 0.15;

        public static double calcularTotal(double subtotal) {
            return calcularTotal(subtotal, iva_Ecuador);
        }

        public static double calcularTotal(double subtotal, double porcentajeIva) {
            if (subtotal < 0) {
                System.out.println("El subtotal no puede ser negatico.");
            }
            if (porcentajeIva < 0) {
                System.out.println("El porcentaje de IVA no puede ser negativo.");
            }
            return subtotal * (1 + porcentajeIva);
        }
    }
}
