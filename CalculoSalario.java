import java.util.Scanner;

//Clase para clacular el salario base
public class CalculoSalario {

    //Método que multiplica las horas trabajadas por el valor de la hora
    public static double calcularSalarioBase(double horasTrabajadas,  double valorHora) {
        return horasTrabajadas * valorHora;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pedimos los datos al usuario
        System.out.print("Ingresa las horas trabajadas: ");
        double horasTrabajadas = scanner.nextDouble();

        System.out.print("Ingresa el valor por hora: ");
        double valorHora = scanner.nextDouble();

        // Calculamos y mostramos el salario base
        double salarioBase = calcularSalarioBase(horasTrabajadas, valorHora);
        System.out.printf("El Salario base es: $%.2f%n", salarioBase);

        scanner.close();
    }
}