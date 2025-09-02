package premiaciondeportistas;

import java.util.Scanner;

public class PremiacionDeportistas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Premiacion premiacion = new Premiacion();
        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== Sistema de Premiación Deportiva ===");
            System.out.println("1. Registrar deportista");
            System.out.println("2. Mostrar deportistas");
            System.out.println("3. Asignar ganadores");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            String opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    System.out.print("Nombre del deportista: ");
                    String nombre = sc.nextLine();
                    System.out.print("ID del deportista: ");
                    String id = sc.nextLine();
                    System.out.print("Disciplina: ");
                    String disciplina = sc.nextLine();
                    Deportista d = new Deportista(nombre, id, disciplina);
                    premiacion.registrarDeportista(d);
                    break;
                case "2":
                    premiacion.mostrarDeportistas();
                    break;
                case "3":
                    premiacion.asignarGanadores();
                    break;
                case "4":
                    salir = true;
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida, intente de nuevo.");
            }
        }
        sc.close();
    }
}
