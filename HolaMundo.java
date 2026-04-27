import java.util.Scanner;

public class HolaMundo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SISTEMA DE DATOS =====");

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Edad: ");
        int edad = sc.nextInt();

        System.out.print("Altura (m): ");
        double altura = sc.nextDouble();

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Altura: " + altura);

        if (edad >= 18) {
            System.out.println("Estado: Mayor de edad");
        } else {
            System.out.println("Estado: Menor de edad");
            System.out.println("Hola Steven - cambio para PR");
        }

        sc.close();
    }
}