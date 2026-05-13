public class Alumno {
    String matricula;
    String nombre;
    String carrera;
    double promedio;

    public Alumno(String matricula, String nombre, String carrera, double promedio) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.carrera = carrera;
        this.promedio = promedio;
    }
    public void mostrarFicha() {
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nombre: " + nombre);
        System.out.println("Carrera: " + carrera);
        System.out.println("Promedio: " + promedio);
    }
    public void estaAprobado() {
        if (promedio >= 6) {
            System.out.println(nombre + " está APROBADO");
        } else {
            System.out.println(nombre + " está REPROBADO");
        }
    }
    public static void main(String[] args) {


        Alumno alumno1 = new Alumno("2025001", "Carlos Ortega", "Informática", 8.7);
        Alumno alumno2 = new Alumno("2025002", "María López", "Diseño Web", 5.4);

        alumno1.mostrarFicha();
        alumno1.estaAprobado();

        System.out.println("---------------------");

        alumno2.mostrarFicha();
        alumno2.estaAprobado();
    }
}