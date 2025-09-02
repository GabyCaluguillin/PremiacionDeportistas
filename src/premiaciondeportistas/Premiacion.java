package premiaciondeportistas;

import java.util.*;

public class Premiacion {
    private Map<String, Set<Deportista>> registro;

    public Premiacion() {
        registro = new HashMap<>();
    }

    public void registrarDeportista(Deportista d) {
        registro.putIfAbsent(d.getDisciplina(), new HashSet<>());
        Set<Deportista> deportistas = registro.get(d.getDisciplina());
        if (deportistas.add(d)) {
            System.out.println("Deportista registrado correctamente en " + d.getDisciplina());
        } else {
            System.out.println("El deportista ya está registrado en " + d.getDisciplina());
        }
    }

    public void mostrarDeportistas() {
        if (registro.isEmpty()) {
            System.out.println("No hay deportistas registrados aún.");
            return;
        }
        System.out.println("\n=== Deportistas por disciplina ===");
        for (String disciplina : registro.keySet()) {
            System.out.println("Disciplina: " + disciplina);
            Set<Deportista> deportistas = registro.get(disciplina);
            if (deportistas.isEmpty()) {
                System.out.println("  No hay deportistas registrados.");
            } else {
                for (Deportista d : deportistas) {
                    System.out.println("  - " + d);
                }
            }
        }
    }

    public void asignarGanadores() {
        if (registro.isEmpty()) {
            System.out.println("No hay deportistas registrados para asignar ganadores.");
            return;
        }
        System.out.println("\n=== Ganadores por disciplina ===");
        Random rand = new Random();
        for (String disciplina : registro.keySet()) {
            Set<Deportista> deportistas = registro.get(disciplina);
            if (!deportistas.isEmpty()) {
                int index = rand.nextInt(deportistas.size());
                List<Deportista> lista = new ArrayList<>(deportistas);
                System.out.println("Disciplina: " + disciplina + " -> Ganador: " + lista.get(index));
            } else {
                System.out.println("Disciplina: " + disciplina + " -> No hay deportistas registrados.");
            }
        }
    }
}
