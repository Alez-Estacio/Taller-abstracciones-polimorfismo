package org.example;

import java.util.Scanner;

public class PrincipalNaves {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENÚ DE NAVES ESPACIALES =====");
            System.out.println("1. Crear lanzadera");
            System.out.println("2. Crear sonda robótica");
            System.out.println("3. Crear cápsula tripulada");
            System.out.println("4. Crear estación espacial");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion;
            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("Debe ingresar un número válido.");
                sc.nextLine();
                continue;
            }

            if (opcion == 5) {
                System.out.println("Programa finalizado por el usuario.");
                break;
            }

            NaveEspacial nave;

            switch (opcion) {
                case 1:
                    nave = new Lanzadera("Falcon", "Órbita terrestre", "Propelente líquido", 28000, 20);
                    break;
                case 2:
                    nave = new SondaRobotica("Voyager", "Júpiter", "Hidracina", 62000);
                    break;
                case 3:
                    nave = new CapsulaTripulada("Orion", "EEI", "Combustible químico", 39000, 4);
                    break;
                case 4:
                    nave = new EstacionEspacial("Aurora", "Órbita baja", "Energía solar", 27600, 6);
                    break;
                default:
                    System.out.println("Opción no válida.");
                    continue;
            }

            nave.mostrarInformacion();
            nave.encenderMotores();
            nave.despegar();
            nave.ejecutarMision();
            nave.comunicar();
            nave.comunicar("Misión desarrollándose correctamente.");

            if (nave instanceof Explorable) {
                ((Explorable) nave).recolectarDatos();
            }

            if (nave instanceof Habitable) {
                ((Habitable) nave).activarSoporteVital();
            }

            if (nave instanceof Acoplable) {
                ((Acoplable) nave).acoplar();
            }

            nave.apagarMotores();
            nave.aterrizar();

            System.out.print("\n¿Desea continuar? (si/no): ");
            String respuesta = sc.nextLine();

            if (respuesta.equalsIgnoreCase("no")) {
                System.out.println("Programa finalizado por el usuario.");
                break;
            }
        }

        sc.close();
    }
}