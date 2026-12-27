package Modelo;

public class Rectangulo_John implements Figura_John {
    private final double base;
    private final double altura;

    public Rectangulo_John(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double area() {
        return base * altura;
    }
}