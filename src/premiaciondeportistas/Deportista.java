package premiaciondeportistas;

public class Deportista {
    private String nombre;
    private String identificacion;
    private String disciplina;

    public Deportista(String nombre, String identificacion, String disciplina) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.disciplina = disciplina;
    }

    public String getNombre() {
        return nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public String getDisciplina() {
        return disciplina;
    }

    @Override
    public String toString() {
        return nombre + " (ID: " + identificacion + ")";
    }
}
