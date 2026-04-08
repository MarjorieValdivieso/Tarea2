public class Curso {
    public String nombre;
    public String codigo;

    private int creditos;
    private int inscritos;

    public Curso() {
        nombre = "Sin curso";
        codigo = "XXX000";
        creditos = 0;
        inscritos = 0;
    }

    public void mostrarInfo() {
        System.out.println("Curso: " + nombre + ", Codigo: " + codigo +
                ", Creditos: " + creditos + ", Inscritos: " + inscritos);
    }


    public void calcularCreditosTotales() {
        int total = creditos * inscritos;
        System.out.println("Total creditos del curso: " + total);
    }
}

