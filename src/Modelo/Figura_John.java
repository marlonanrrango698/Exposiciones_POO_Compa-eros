package Modelo;

public interface Figura_John {
    double area();

    default String descripcion() {
        return getClass().getSimpleName() + " con área " + String.format("%.2f", area());
    }
}