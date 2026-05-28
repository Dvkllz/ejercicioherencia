package texto3_geometria;

import java.util.Scanner;

public class CirculoGeom {
    protected double radio;

    public void leerRadio(Scanner scanner) {
        System.out.print("Ingrese el radio: ");
        this.radio = scanner.nextDouble();
    }

    public double area() {
        return Math.PI * Math.pow(radio, 2);
    }

    public double circunferencia() {
        return 2 * Math.PI * radio;
    }
}