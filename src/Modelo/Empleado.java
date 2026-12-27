package com.ejemplo.abstractas;

public abstract class Empleado {
    protected final String nombre;

    protected Empleado(String nombre) {
        this.nombre = nombre;
    }

    public abstract double salario();

    public void mostrar() {
        System.out.printf("%s: $%.2f%n", nombre, salario());
    }
}