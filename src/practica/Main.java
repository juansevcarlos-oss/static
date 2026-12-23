package practica;

public class Main {
    public static void main(String[] args) {
        Estudiante e1 = new Estudiante("Ana");
        Estudiante e2 = new Estudiante("Carlos");

        e1.mostrarInfo();
        e2.mostrarInfo();

        Estudiante.cambiarInstitucion("Instituto Tecnológico Quito");

        System.out.println("\n--- Después de cambiar la variable estática ---");
        e1.mostrarInfo();
        e2.mostrarInfo();
    }
}
