package com.mycompany.gestionnotas;
import java.util.Scanner;
public class GestionNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] notas = new double[50];
        int total = 0;
        int op = 0;

        while (op != 4) {
            System.out.println("----- MENU -----");
            System.out.println("1. Añadir nota");
            System.out.println("2. Mostrar notas");
            System.out.println("3. Calcular media");
            System.out.println("4. Salir");
            System.out.print("Opcion: ");

            if (sc.hasNextInt()) {
                op = sc.nextInt();
            } else {
                System.out.println("Debes introducir un numero.");
                sc.next();
                continue;
            }

            if (op == 1) {
                System.out.print("Introduce nota: ");
                if (sc.hasNextDouble()) {
                    double n = sc.nextDouble();
                    notas[total] = n;
                    total++;
                    System.out.println("Nota guardada");
                } else {
                    System.out.println("La nota debe ser un numero.");
                    sc.next();
                }
            } else if (op == 2) {
                if (total == 0) {
                    System.out.println("No hay notas");
                } else {
                    for (int i = 0; i < total; i++) {
                        System.out.println("Nota " + (i + 1) + ": " + notas[i]);
                    }
                }
            } else if (op == 3) {
                if (total == 0) {
                    System.out.println("No hay notas para calcular la media");
                } else {
                    double suma = 0;
                    for (int i = 0; i < total; i++) {
                        suma = suma + notas[i];
                    }
                    double media = suma / total;
                    System.out.println("Media: " + media);
                }
            } else if (op == 4) {
                System.out.println("Saliendo...");
            } else {
                System.out.println("Opcion incorrecta");
            }
        }
        sc.close();
    }
}
