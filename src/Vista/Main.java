/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import Modelo.Circulo;
import Modelo.Circulo_John;
import Modelo.Clinica;
import Modelo.Contador;
import Modelo.Conversor;
import Modelo.Figura_John;
import Modelo.Pedido;
import Modelo.Rectangulo_John;
import Modelo.Rombo;
import com.ejemplo.abstractas.Docente;
import com.ejemplo.abstractas.Empleado;
import controlador.BibliotecaControlador;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import modelo.Animal_Nider;
import modelo.Gato_Nider;
import modelo.Perro_Nider;
import modelo.agregacion.Computadora;
import modelo.agregacion.Periferico;
import modelo.asociacion.Cliente;
import modelo.asociacion.Pedido_Jefferson;
import modelo.composicion.Factura;
import modelo.dependencia.Documento;
import modelo.dependencia.Impresora;
import modelo.herencia.Gallina;
import modelo.herencia.Gato;
import modelo.herencia.Perro;
import validador.ValidadorEcuador;

/**
 *
 * @author User
 */
public class Main {

    /*private static Scanner teclado = new Scanner(System.in);
    private static BibliotecaControlador controlador = new BibliotecaControlador(); */
    public static void main(String[] args) {
        /* Circulo cir = new Circulo(10);
        Rombo rom = new Rombo(9, 5, 4);
        
        System.out.println("RESULTADOS CIRCULO");
        System.out.println("El Diametro es: " + cir.getDiametro());
        System.out.println("El Perimetro es: " + cir.calculOPerimetro());
        System.out.println("El Area es: " + cir.calculoArea());
        
        System.out.println("");
        System.out.println("=================================================");
        System.out.println("RESULTADOS ROMBO");
        System.out.println("El Perimetro es: " + rom.calculOPerimetro());
        System.out.println("El Area es: " + rom.calculoArea());
         */

 /*  Clinica doc1 = new Clinica();
        doc1.setNombreDoctor("Dra. Ana");
        
        Clinica doc2 = new Clinica();
        doc2.setNombreDoctor("Dr. Juan");
        
        Clinica.registrarTurno();
        Clinica.registrarTurno();
        Clinica.registrarTurno();
        Clinica.registrarTurno();
        Clinica.registrarTurno();
        
        System.out.println("Turnos Totales en la Clinica: " + Clinica.getTurnosTotales());
         */
 /* Contador c1 = new Contador();
        Contador c2 = new Contador();
        Contador c3 = new Contador();
        
        System.out.println("Total de instancias creadas: " + Contador.getTotalInstancias());
         */
 /*double temp = Conversor.convertir(18.5);
       
       double distan = Conversor.convertir(1250.5," Kilometros");
       
        System.out.println("La conversion a °F es: " + temp); 
       System.out.println("La conversion a Km es: " + distan);
         */
 /* Pedido pedid = new Pedido(100.0);
        
        double totalEstandar = Pedido.CalculadoraImpuestos.calcularTotal(pedid.getSubtotal());
        
        double totalEspecial = Pedido.CalculadoraImpuestos.calcularTotal(pedid.getSubtotal(), 0.12);
        
        System.out.println("Total con IVA 15%: " + totalEstandar);
        System.out.println("Total con IVA 12%: " + totalEspecial);
         */
        // ========================================= EJERCICIO STEVEN RODRIGUEZ ============================================================
        /*int opcion;
        do { // do-while: muestra el menú al menos una vez y repite hasta elegir 0
            mostrarMenu();
            opcion = leerEntero("Elige una opción: ");
            switch (opcion) { // elige qué hacer según el número (case 1 -> ... significa "si es 1, haz esto")
                case 1 ->
                    inscribirSocio();
                case 2 ->
                    agregarLibro();
                case 3 ->
                    mostrarLista(controlador.listarLibros(), "No hay libros todavía.");
                case 4 ->
                    pedirPrestamo();
                case 5 ->
                    renovarPrestamo();
                case 6 ->
                    verPrestamos();
                case 0 ->
                    System.out.println("Hasta luego.");
                default ->
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== " + controlador.getNombreBiblioteca() + " ===");
        System.out.println("1. Inscribir socio");
        System.out.println("2. Agregar libro");
        System.out.println("3. Ver libros");
        System.out.println("4. Pedir préstamo");
        System.out.println("5. Renovar préstamo");
        System.out.println("6. Ver préstamos de un socio");
        System.out.println("0. Salir");
    }

    private static void inscribirSocio() {
        String nombre = leerTexto("Nombre: ");
        String codigo = leerTexto("Código: ");
        if (controlador.inscribirSocio(nombre, codigo)) {
            System.out.println("Socio inscrito.");
        } else {
            System.out.println("Ya existe un socio con ese código.");
        }
    }

    private static void agregarLibro() {
        String titulo = leerTexto("Título: ");
        int cantidad = leerEntero("Cantidad de ejemplares: ");
        controlador.agregarLibro(titulo, Math.max(cantidad, 1));
        System.out.println("Libro agregado.");
    }

    private static void pedirPrestamo() {
        mostrarLista(controlador.listarLibros(), "No hay libros todavía.");
        String codigo = leerTexto("Código del socio: ");
        int libro = leerEntero("Número del libro: ");
        System.out.println(controlador.prestar(codigo, libro));
    }

    private static void renovarPrestamo() {
        String codigo = leerTexto("Código del socio: ");
        int numero = leerEntero("Número del préstamo: ");
        System.out.println(controlador.renovar(codigo, numero));
    }

    private static void verPrestamos() {
        String codigo = leerTexto("Código del socio: ");
        List<String> prestamos = controlador.prestamosDe(codigo);
        if (prestamos == null) {
            System.out.println("No existe un socio con ese código.");
        } else {
            mostrarLista(prestamos, "Ese socio no tiene préstamos.");
        }
    }

    private static void mostrarLista(List<String> lineas, String mensajeVacio) {
        if (lineas.isEmpty()) {
            System.out.println(mensajeVacio);
        }
        lineas.forEach(System.out::println); // imprime cada texto de la lista
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return teclado.nextLine().trim(); // trim quita espacios sobrantes
    }

    private static int leerEntero(String mensaje) {
        while (true) { // repite hasta que escriba un número válido
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException e) { // salta si el texto no es un número
                System.out.println("Escribe un número.");
            }
        }
         */
        // ========================================= EJERCICIO JEFFERSON PEREZ ============================================================
        // -------------------------- Ejemplo de Asociación ----------------------------------------------
        //Aqui estamos instanciando un cliente
        /* Cliente c1 = new Cliente("Maria Torres");

        //Instanciar Pedido
        Pedido_Jefferson p1 = new Pedido_Jefferson(101, c1);

        p1.mostrarPedido();

        // -------------------------- Ejemplo de Agregación ----------------------------------------------
        Periferico mouse = new Periferico("Mouse óptico");

        Computadora pc = new Computadora("HP", mouse);

        pc.setPeriferico(null);
        pc.setPeriferico(mouse);
        pc.mostrarEquipo();

        // -------------------------- Ejemplo de Composición ----------------------------------------------
        Factura factura = new Factura(1001, "Teclado", 25.50);

        factura.mostrarFactura();

        // -------------------------- Ejemplo de Herencia ----------------------------------------------
        Perro p = new Perro("Labrador", true, "Firulais", 3, 12.0);
        Gato g = new Gato("Blanco", true, "Michu", 2, 4.0);
        Gallina ga = new Gallina(6, true, "Clotilde", 1, 2.0);

        p.ladrar();
        System.out.println("Dosis vacuna perro: " + p.calcularDosisVacuna() + " ml\n");

        g.maullar();
        System.out.println("Dosis vacuna gato: " + g.calcularDosisVacuna() + " ml\n");

        ga.cacarear();
        System.out.println("Dosis vacuna Gallina: " + ga.calcularDosisVacuna() + " ml\n");

        // -------------------------- Ejemplo de Dependencia ----------------------------------------------
        Impresora imp = new Impresora("Epson");
        Documento doc1 = new Documento("Informe_UML.pdf");
        Documento doc2 = new Documento("Facutra_1001.pdf");

        imp.imprimir(doc1);
        imp.imprimir(doc2);
         */
        // ========================================= EJERCICIO NIDER YANEZ ============================================================
        /*Animal_Nider[] animales = {
            new Perro_Nider("Firulais"),
            new Gato_Nider("Michi"),};

        for (Animal_Nider a : animales) {
            a.presentarse();
            a.hacerSonido();
            System.out.println("-----");
        }
         */
        // ========================================= EJERCICIO RONAL CUPICHAMBA ============================================================
        /*Scanner scanner = new Scanner(System.in);
        ValidadorEcuador validador = new ValidadorEcuador();

        System.out.println("=== SISTEMA DE VALIDACIÓN DE DATOS ECUADOR ===");

        // 1. Validación de teléfono celular
        System.out.print("\nIngrese un número de celular (ej. 0991234567): ");
        String celular = scanner.nextLine();
        boolean celularValido = validador.validarCelular(celular);
        System.out.println("Resultado celular: " + validador.obtenerEstado(celularValido));

        // 2. Validación de cédula de identidad
        System.out.print("\nIngrese un número de cédula (10 dígitos): ");
        String cedula = scanner.nextLine();
        boolean cedulaValida = validador.validarCedula(cedula);
        System.out.println("Resultado cédula: " + validador.obtenerEstado(cedulaValida));

        // 3. Extracción de correos desde un bloque de texto
        String comunicado = "Para soporte técnico escriba a soporte@empresa.ec o "
                + "contacte a la coordinación académica mediante coord.sistemas@universidad.edu.ec "
                + "antes del viernes.";

        System.out.println("\nTexto analizado:");
        System.out.println("\"" + comunicado + "\"");

        List<String> correos = validador.extraerCorreos(comunicado);
        System.out.println("\nCorreos electrónicos extraídos (" + correos.size() + "):");
        for (String correo : correos) {
            System.out.println(" - " + correo);
        }

        scanner.close();*/
        // ========================================= EJERCICIO SILVIA PUPIALES ============================================================
        /*System.out.println("1.- Borrar palabra repetida");
        String texto1 = "La casa y la puerta";
        Pattern regla1 = Pattern.compile("la");
        Matcher buscador1 = regla1.matcher(texto1);
        System.out.println(buscador1.replaceAll(""));

        //Encontrar cada vez que aparece
        System.out.println("\n--- 2. Buscar cada aparicion ---");
        String texto2 = "Java 10 y Java 21";
        Pattern regla2 = Pattern.compile("Java");
        Matcher buscador2 = regla2.matcher(texto2);
        while (buscador2.find()) {
            System.out.println("Hallado: " + buscador2.group());
        }

        //Sacar solo numeros
        System.out.println("\n--- 3. Solo numeros ---");
        String texto3 = "Factura 45 por 120 dolares";
        Pattern regla3 = Pattern.compile("[0-9]+");
        Matcher buscador3 = regla3.matcher(texto3);
        while (buscador3.find()) {
            System.out.println(buscador3.group());
        }
         */
                // ========================================= EJERCICIO JOHN BENAVIDES ============================================================
                // ---------------EJEMPLO ABSTRACTAS---------------------------------------
                Empleado docente = new Docente("Ana", 1200);
        docente.mostrar();
        // -------------------- EJEMPLO INTERFACES -----------------------------------------
        List<Figura_John> figuras = List.of(new Circulo_John(2), new Rectangulo_John(3, 4));

        for (Figura_John f : figuras) {
            System.out.println(f.descripcion());
        }

    }
}
