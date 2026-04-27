import java.util.Scanner;

public class HolaMundo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ENCABEZADO
        System.out.println("=====================================");
        System.out.println("   DATOS PERSONALES DEL ESTUDIANTE   ");
        System.out.println("=====================================");

        // DATOS FIJOS
        System.out.println("Nombre: Steven Arribasplata");
        System.out.println("Universidad: Universidad Privada del Norte");
        System.out.println("Carrera: Ingenieria de Sistemas");
        System.out.println("Correo: N00243860@upn.pe");

        System.out.println("=====================================");

        // INTERACCIÓN
        System.out.print("Ingresa tu edad: ");
        int edad = sc.nextInt();

        if (edad >= 18) {
            System.out.println("Eres mayor de edad.");
        } else {
            System.out.println("Eres menor de edad.");
        }

        int futuro = edad + 5;
        System.out.println("En 5 años tendrás: " + futuro + " años.");

        sc.close();
    }
}