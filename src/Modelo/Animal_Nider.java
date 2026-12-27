package modelo;


public abstract class Animal_Nider {

    protected String nombre;

    public Animal_Nider(String nombre) {
        this.nombre = nombre;
    }

    public abstract void hacerSonido();

    public void presentarse() {
        System.out.println("Hola, soy " + nombre);
    }
}
