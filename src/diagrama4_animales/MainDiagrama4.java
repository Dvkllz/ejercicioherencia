package diagrama4_animales;

import java.util.Scanner;

public class MainDiagrama4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n--- CREANDO MASCOTAS ---");
        System.out.print("Ingresa el nombre de tu Gato: ");
        String nombreGato = scanner.nextLine();
        Cat gatito = new Cat(nombreGato);

        System.out.print("Ingresa el nombre de tu Perro: ");
        String nombrePerro = scanner.nextLine();
        Dog perrito = new Dog(nombrePerro);

        System.out.println("\n--- RESULTADO ANIMALES ---");
        System.out.print("El gato dice: ");
        gatito.greets();
        System.out.println(gatito.toString());

        System.out.print("El perro dice: ");
        perrito.greets();
        System.out.println(perrito.toString());
    }
}