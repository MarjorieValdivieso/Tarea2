public class Main {
    public static void main(String[] args) {

        Estudiante e1 = new Estudiante();
        e1.nombre = "Marjorie Valdivieso";
        e1.edad = 20;
        e1.mostrarInfo();
        e1.nota1 = 8.5;
        e1.nota2 = 9.0;
        e1.nota3 = 7.5;
        e1.calcularPromedio();

        Estudiante e2 = new Estudiante();
        e2.nombre = "Carlos Borja";
        e2.edad = 21;
        e2.mostrarInfo();
        e2.nota1 = 7.0;
        e2.nota2 = 8.0;
        e2.nota3 = 9.0;
        e2.calcularPromedio();

        Curso c1 = new Curso();
        c1.nombre = "Programacion";
        c1.codigo = "PRO262";
        c1.creditos = 4;
        c1.inscritos = 30;
        c1.mostrarInfo();
        c1.calcularCreditosTotales();

        Curso c2 = new Curso();
        c2.nombre = "Electricidad";
        c2.codigo = "ELT264";
        c2.creditos = 3;
        c2.inscritos = 25;
        c2.mostrarInfo();
        c2.calcularCreditosTotales();

        Profesor p1 = new Profesor();
        p1.nombre = "Luis Yepez";
        p1.departamento = "Tecnologia";
        p1.mostrarInfo();

        Profesor p2 = new Profesor();
        p2.nombre = "Maria Arias";
        p2.departamento = "Ingenieria";
        p2.mostrarInfo();
    }
}
