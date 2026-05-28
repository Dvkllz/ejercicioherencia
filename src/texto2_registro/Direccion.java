package texto2_registro;

import java.util.Scanner;

public class Direccion extends Nombre {
    private String calle;
    private String ciudad;
    private String provincia;
    private String codigoPostal;

    public void nueva_direccion(Scanner scanner) {
        System.out.print("Ingrese calle: ");
        this.calle = scanner.nextLine();
        System.out.print("Ingrese ciudad: ");
        this.ciudad = scanner.nextLine();
        System.out.print("Ingrese provincia: ");
        this.provincia = scanner.nextLine();
        System.out.print("Ingrese código postal: ");
        this.codigoPostal = scanner.nextLine();
    }

    public void nuevo_nombre(Scanner scanner) {
        super.leer_nombre(scanner);
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Dirección: " + calle + ", " + ciudad + ", " + provincia + " (CP: " + codigoPostal + ")");
    }
}