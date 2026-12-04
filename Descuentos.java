import java.util.Scanner;
public class Descuentos {

    public static double calcularDescuento(double salarioBase, double porcentajeDescuento) {
        return salarioBase * (porcentajeDescuento / 100.0);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el salario base: ");
        double salarioBase = scanner.nextDouble();

        System.out.print("Ingrese el porcentaje de descuento: ");
        double porcentajeDescuento = scanner.nextDouble();

        double valorDescuento = calcularDescuento(salarioBase, porcentajeDescuento);

        System.out.println("El valor del descuento es: $" + valorDescuento);

        scanner.close();
    }
}