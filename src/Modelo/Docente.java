package com.ejemplo.abstractas;

public class Docente extends Empleado {
    private final double sueldoBase;

    public Docente(String nombre, double sueldoBase) {
        super(nombre);
        this.sueldoBase = sueldoBase;
    }

    @Override
    public double salario() {
        return sueldoBase;
    }
}