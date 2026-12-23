package ejercicio2;

public class Conversor {

    public static double convertir(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public static double convertir(double metros, String tipo) {
        if (tipo.equalsIgnoreCase("distancia")) {
            return metros / 1000.0;
        }
        return metros;
    }

    public static void main(String[] args) {
        double tempF = Conversor.convertir(25.0);
        double distKm = Conversor.convertir(1500.0, "distancia");

        System.out.println("25 °C en Fahrenheit: " + tempF + " °F");
        System.out.println("1500 m en Kilómetros: " + distKm + " km");
    }
}
