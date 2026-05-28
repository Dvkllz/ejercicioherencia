package texto2_registro;

import java.util.Scanner;

public class Nombre {
    protected String nombre;
    protected String primerApellido;
    protected String segundoApellido;

    public void leer_nombre(Scanner scanner) {
        System.out.print("Ingrese nombre: ");
        this.nombre = scanner.nextLine();
        System.out.print("Ingrese primer apellido: ");
        this.primerApellido = scanner.nextLine();
        System.out.print("Ingrese segundo apellido: ");
        this.segundoApellido = scanner.nextLine();
    }

    public void mostrar() {
        System.out.println("Nombre completo: " + nombre + " " + primerApellido + " " + segundoApellido);
    }
}