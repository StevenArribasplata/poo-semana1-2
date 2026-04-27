public class PromedioEstudiante {

    public static void main(String[] args) {

        // Datos del estudiante
        String nombre = "Steven Arribasplata";
        String universidad = "Universidad Privada del Norte";
        String carrera = "Ingenieria de Sistemas";

        System.out.println("===== DATOS DEL ESTUDIANTE =====");
        System.out.println("Nombre: " + nombre);
        System.out.println("Universidad: " + universidad);
        System.out.println("Carrera: " + carrera);
        System.out.println();

        // CURSO 1: Estructura de Datos
        String curso1 = "Estructura de Datos";
        String profesor1 = "Hugo Chumpis";
        double p1_1 = 15;
        double p2_1 = 16;
        double parcial1 = 14;
        double final1 = 17;

        double promedio1 = (p1_1 + p2_1 + parcial1 + final1) / 4;

        // CURSO 2: Matemática Discreta
        String curso2 = "Matematica Discreta";
        String profesor2 = "Cesar Sierra";
        double p1_2 = 13;
        double p2_2 = 15;
        double parcial2 = 16;
        double final2 = 14;

        double promedio2 = (p1_2 + p2_2 + parcial2 + final2) / 4;

        // CURSO 3: Programación Orientada a Objetos
        String curso3 = "Programacion Orientada a Objetos";
        String profesor3 = "Victor Muguerza";
        double p1_3 = 18;
        double p2_3 = 17;
        double parcial3 = 16;
        double final3 = 19;

        double promedio3 = (p1_3 + p2_3 + parcial3 + final3) / 4;

        // Mostrar resultados por curso
        System.out.println("===== NOTAS POR CURSO =====");

        System.out.println("\nCurso: " + curso1);
        System.out.println("Profesor: " + profesor1);
        System.out.println("Practica 1: " + p1_1);
        System.out.println("Practica 2: " + p2_1);
        System.out.println("Parcial: " + parcial1);
        System.out.println("Final: " + final1);
        System.out.println("Promedio: " + promedio1);

        System.out.println("\nCurso: " + curso2);
        System.out.println("Profesor: " + profesor2);
        System.out.println("Practica 1: " + p1_2);
        System.out.println("Practica 2: " + p2_2);
        System.out.println("Parcial: " + parcial2);
        System.out.println("Final: " + final2);
        System.out.println("Promedio: " + promedio2);

        System.out.println("\nCurso: " + curso3);
        System.out.println("Profesor: " + profesor3);
        System.out.println("Practica 1: " + p1_3);
        System.out.println("Practica 2: " + p2_3);
        System.out.println("Parcial: " + parcial3);
        System.out.println("Final: " + final3);
        System.out.println("Promedio: " + promedio3);

        // Promedio general
        double promedioGeneral = (promedio1 + promedio2 + promedio3) / 3;

        System.out.println("\n===== PROMEDIO GENERAL =====");
        System.out.println("Promedio final del estudiante: " + promedioGeneral);
    }
}