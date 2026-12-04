import java.util.Scanner;

//Clase para clacular el salario base
public class CalculoSalario {

    //Método que multiplica las horas trabajadas por el valor de la hora
    public static double calcularSalarioBase(double horasTrabajadas,  double valorHora) {
        return horasTrabajadas * valorHora;
    }
    
    public static double calcularSalarioNeto(double salarioBase, double pagoHorasExtra, double descuentos) {
        return salarioBase + pagoHorasExtra - descuentos;  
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
        
        System.out.print("Ingresar el pago de las horas extra: ");
        double pagoHorasExtra = scanner.nextDouble();
        
        System.out.print("Ingresar el total de Descuentos: ");
        double descuentos = scanner.nextDouble();
        
        double salarioNeto = calcularSalarioNeto(salarioBase, pagoHorasExtra, descuentos);
        System.out.printf("El salario neto es: $%.2f%n", salarioNeto);

        scanner.close();
    }
}