import java.util.Scanner;

public class Semana2_Edad {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitar nombre
        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine();

        // Solicitar año de nacimiento
        System.out.print("Ingrese su año de nacimiento: ");
        int anioNacimiento = sc.nextInt();

        // Calcular edad aproximada (año actual = 2025)
        int edad = 2025 - anioNacimiento;

        // Mostrar mensaje
        System.out.println("Hola " + nombre + ", tu edad aproximada es: " + edad + " años.");
    }
}
