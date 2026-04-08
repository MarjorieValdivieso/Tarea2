
public class Estudiante {
    public String nombre;
    public int edad;

    private String carrera;
    private double nota1;
    private double nota2;
    private double nota3;

    public Estudiante() {
        nombre = "Sin nombre";
        edad = 0;
        carrera = "Sin carrera";
        nota1 = 0;
        nota2 = 0;
        nota3 = 0;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre + ", Edad: " + edad + ", Carrera: " + carrera);
    }


    public void calcularPromedio() {
        double promedio = (nota1 + nota2 + nota3) / 3;
        System.out.println("Promedio: " + promedio);
    }
}
