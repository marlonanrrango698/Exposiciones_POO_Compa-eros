package modelo;

public class Gato_Nider extends Animal_Nider {

    public Gato_Nider(String nombre) {
        super(nombre);
    }



    @Override
    public void hacerSonido() {
        System.out.println("Miau miau");
    }
}
