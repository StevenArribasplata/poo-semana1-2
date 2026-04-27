import java.util.Scanner;

public class HolaMundo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa tu nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingresa tu edad: ");
        int edad = sc.nextInt();

        if (edad >= 18) {
            System.out.println(nombre + ", eres mayor de edad.");
        } else {
            System.out.println(nombre + ", eres menor de edad.");
        }

        int futuro = edad + 10;
        System.out.println("En 10 años tendrás " + futuro + " años.");

        sc.close();
    }
}