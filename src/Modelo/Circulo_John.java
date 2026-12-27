package Modelo;

public class Circulo_John implements Figura_John {
    private final double radio;

    public Circulo_John(double radio) {
        this.radio = radio;
    }

    @Override
    public double area() {
        return Math.PI * radio * radio;
    }
}