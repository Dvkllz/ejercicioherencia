package texto2_registro;

import java.util.Scanner;

public class MainTexto2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Direccion persona = new Direccion();

        System.out.println("\n--- REGISTRO DE PERSONA Y DIRECCIÓN ---");
        persona.nuevo_nombre(scanner);
        persona.nueva_direccion(scanner);

        System.out.println("\n--- DATOS REGISTRADOS ---");
        persona.mostrar();
    }
}