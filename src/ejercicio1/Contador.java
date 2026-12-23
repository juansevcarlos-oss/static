package ejercicio1;

public class Contador {
    private static int totalInstancias = 0;

    public Contador() {
        totalInstancias++;
    }

    public static int getTotalInstancias() {
        return totalInstancias;
    }

    public static void main(String[] args) {
        new Contador();
        new Contador();
        new Contador();

        System.out.println("Total de instancias creadas: " + Contador.getTotalInstancias());
    }
}
