public class Profesor {
    public String nombre;
    public String departamento;

    private int experiencia;
    private String titulo;

    public Profesor() {
        nombre = "Sin nombre";
        departamento = "Sin departamento";
        experiencia = 0;
        titulo = "Sin título";
    }

    public void mostrarInfo() {
        System.out.println("Profesor: " + nombre + ", Departamento: " + departamento +
                ", Experiencia: " + experiencia + " años, Título: " + titulo);
    }
}
