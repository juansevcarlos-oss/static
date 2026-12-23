package ejercicio3;

public class Pedido {
    private double subtotal;

    public Pedido(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public static class CalculadoraImpuestos {
        public static final double IVA_ECUADOR = 0.15;

        public static double calcularTotalConIVA(double subtotal, double porcentajeIVA) {
            return subtotal + (subtotal * porcentajeIVA);
        }

        public static double calcularTotalConIVA(double subtotal) {
            return calcularTotalConIVA(subtotal, IVA_ECUADOR);
        }
    }

    public static void main(String[] args) {
        Pedido pedido = new Pedido(100.0);

        double totalEcuador = Pedido.CalculadoraImpuestos.calcularTotalConIVA(pedido.getSubtotal());
        double totalPersonalizado = Pedido.CalculadoraImpuestos.calcularTotalConIVA(pedido.getSubtotal(), 0.12);

        System.out.println("Subtotal: $" + pedido.getSubtotal());
        System.out.println("Total con IVA Ecuador (15%): $" + totalEcuador);
        System.out.println("Total con IVA ajustado (12%): $" + totalPersonalizado);
    }
}
