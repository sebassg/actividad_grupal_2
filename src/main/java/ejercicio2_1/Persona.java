package ejercicio2_1;

import java.util.Scanner;

/**
 * Esta clase define objetos de tipo Persona con un nombre, apellidos,
 * número de documento de identidad y año de nacimiento.
 * @version 1.2/2020
 */
public class Persona {

    String nombre;
    String apellidos;
    String numeroDocumentoIdentidad;
    int añoNacimiento;

    /**
     * Constructor de la clase Persona
     * @param nombre Parámetro que define el nombre de la persona
     * @param apellidos Parámetro que define los apellidos de la persona
     * @param numeroDocumentoIdentidad Parámetro que define el número del documento de identidad
     * @param añoNacimiento Parámetro que define el año de nacimiento de la persona
     */
    Persona(String nombre, String apellidos, String numeroDocumentoIdentidad, int añoNacimiento) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.numeroDocumentoIdentidad = numeroDocumentoIdentidad;
        this.añoNacimiento = añoNacimiento;
    }

    /**
     * Método que imprime en pantalla los datos de una persona
     */
    void imprimir() {
        System.out.println("Nombre = " + nombre);
        System.out.println("Apellidos = " + apellidos);
        System.out.println("Número de documento de identidad = " + numeroDocumentoIdentidad);
        System.out.println("Año de nacimiento = " + añoNacimiento);
        System.out.println();
    }

    /**
     * Método main que solicita datos por teclado, crea dos personas e imprime sus datos
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Datos de la Persona 1 ===");
        System.out.print("Nombre: ");
        String nombre1 = scanner.nextLine();
        System.out.print("Apellidos: ");
        String apellidos1 = scanner.nextLine();
        System.out.print("Número de documento de identidad: ");
        String doc1 = scanner.nextLine();
        System.out.print("Año de nacimiento: ");
        int año1 = scanner.nextInt();
        scanner.nextLine();

        System.out.println("\n=== Datos de la Persona 2 ===");
        System.out.print("Nombre: ");
        String nombre2 = scanner.nextLine();
        System.out.print("Apellidos: ");
        String apellidos2 = scanner.nextLine();
        System.out.print("Número de documento de identidad: ");
        String doc2 = scanner.nextLine();
        System.out.print("Año de nacimiento: ");
        int año2 = scanner.nextInt();
        scanner.nextLine();

        Persona p1 = new Persona(nombre1, apellidos1, doc1, año1);
        Persona p2 = new Persona(nombre2, apellidos2, doc2, año2);

        System.out.println("\n=== Información de las personas ===");
        p1.imprimir();
        p2.imprimir();

        scanner.close();
    }
}
