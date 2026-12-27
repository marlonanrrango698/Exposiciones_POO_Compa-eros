package modelo;

public class Perro_Nider extends Animal_Nider {

    public Perro_Nider(String nombre) {
        super(nombre); 
    }

    @Override
    public void hacerSonido() {
        System.out.println("Guau guau");
    }
}
