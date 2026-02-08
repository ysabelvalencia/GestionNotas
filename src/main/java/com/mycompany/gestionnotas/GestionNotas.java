package com.mycompany.gestionnotas;
import java.util.Scanner;
//CÓDIGO REFACTORIZADO

public class GestionNotas {
    // Numero maximo de notas que se pueden almacenar en el programa
    private static final int MAX_NOTAS = 50;
    // Metodo principal del programa. Controla el menu y el flujo general.
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[MAX_NOTAS];
        int totalNotas = 0;
        int opcion = 0;

        while (opcion != 4) {
            mostrarMenu();
            opcion = leerOpcion(scanner);
            if (opcion == 1) {
                totalNotas = añadirNota(scanner, notas, totalNotas);
            } else if (opcion == 2) {
                mostrarNotas(notas, totalNotas);
            } else if (opcion == 3) {
                calcularMedia(notas, totalNotas);
            } else if (opcion == 4) {
                System.out.println("Saliendo...");
            } else {
                System.out.println("Opcion incorrecta");
            }
        }

        scanner.close();
    }
    // Muestra por pantalla las opciones disponibles del menu
    private static void mostrarMenu() {
        System.out.println("----- MENU -----");
        System.out.println("1. Añadir nota");
        System.out.println("2. Mostrar notas");
        System.out.println("3. Calcular media");
        System.out.println("4. Salir");
        System.out.print("Opcion: ");
    }
    // Lee la opcion del menu y comprueba que el usuario introduzca un numero
    private static int leerOpcion(Scanner scanner) {
        if (scanner.hasNextInt()) {
            return scanner.nextInt();
        } else {
            System.out.println("Debes introducir un numero.");
            scanner.next(); // Limpia la entrada incorrecta
            return -1;
        }
    }
    // Pide una nota al usuario y la guarda si es correcta
    private static int añadirNota(Scanner scanner, double[] notas, int totalNotas) {

        if (totalNotas >= MAX_NOTAS) {
            System.out.println("No se pueden guardar mas notas.");
            return totalNotas;
        }
        System.out.print("Introduce nota: ");
        if (scanner.hasNextDouble()) {
            double nota = scanner.nextDouble();
            notas[totalNotas] = nota;
            System.out.println("Nota guardada");
            return totalNotas + 1;
        } else {
            System.out.println("La nota debe ser un numero.");
            scanner.next(); // Limpia la entrada incorrecta
            return totalNotas;
        }
    }
    // Muestra todas las notas almacenadas hasta el momento
    private static void mostrarNotas(double[] notas, int totalNotas) {

        if (totalNotas == 0) {
            System.out.println("No hay notas");

        } else {
            for (int i = 0; i < totalNotas; i++) {
                System.out.println("Nota " + (i + 1) + ": " + notas[i]);
            }
        }
    }
    // Calcula y muestra la media de las notas guardadas
    private static void calcularMedia(double[] notas, int totalNotas) {

        if (totalNotas == 0) {
            System.out.println("No hay notas para calcular la media");
            return;
        }
        double suma = 0;
        // Suma todas las notas para obtener la media
        for (int i = 0; i < totalNotas; i++) {
            suma += notas[i];
        }
        double media = suma / totalNotas;
        System.out.println("Media: " + media);
    }
}