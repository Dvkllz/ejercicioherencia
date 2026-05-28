package texto3_geometria;

import java.util.Scanner;

public class CilindroGeom extends CirculoGeom {
    protected double altura;

    public void leerAltura(Scanner scanner) {
        System.out.print("Ingrese la altura del cilindro: ");
        this.altura = scanner.nextDouble();
    }

    @Override
    public double area() {
        return (2 * Math.PI * radio * altura) + (2 * super.area());
    }

    public double volumen() {
        return super.area() * altura;
    }
}