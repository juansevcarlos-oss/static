package practica;

public class Estudiante {
    public static String institucion = "Universidad Nacional";
    private static int siguienteId = 1;

    private int id;
    private String nombre;

    public Estudiante(String nombre) {
        this.id = siguienteId++;
        this.nombre = nombre;
    }

    public void mostrarInfo() {
        System.out.println("ID: " + id + " | Nombre: " + nombre + " | Institución: " + institucion);
    }

    public static void cambiarInstitucion(String nuevaInstitucion) {
        institucion = nuevaInstitucion;
    }
}
