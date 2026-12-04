import java.util.Scanner;

class HorasExtra {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double horasExtra;
        double valorHoraExtra;
        double pagoHorasExtra;

        System.out.print("Ingresa la cantidad de horas extra: ");
        horasExtra = scanner.nextDouble();

        System.out.print("Ingresa el valor de cada hora extra: ");
        valorHoraExtra = scanner.nextDouble();

        pagoHorasExtra = horasExtra * valorHoraExtra;

        System.out.println("El pago por horas extra es: $" + pagoHorasExtra);

        scanner.close();
    }
}
