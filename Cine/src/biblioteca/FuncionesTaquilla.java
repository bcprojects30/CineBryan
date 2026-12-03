package biblioteca;

public class FuncionesTaquilla {

    public static void mostrarTitulo() {
        System.out.println("====================");
        System.out.println("CINE ESPE - TICKET");
        System.out.println("====================");
    }

    public static double calcularSubtotal(int entradas, double precio) {
        return entradas * precio;
    }

    public static boolean tieneDescuento(int entradas) {
        return entradas >= 5;
    }

    public static double calcularDescuento(double subtotal, int entradas) {
        if (tieneDescuento(entradas)) {
            return subtotal * 0.10;
        }
        return 0;
    }

    public static int calcularPuntos(double total) {
        return (int) (total / 5);
    }

    public static void mostrarTicket(String nombre, double subtotal, double descuento, double total, int puntos) {
        System.out.println("====================");
        System.out.println("TICKET DE COMPRA");
        System.out.printf("Cliente: %s%n", nombre);
        System.out.printf("Subtotal: %.2f%n", subtotal);
        System.out.printf("Descuento: %.2f%n", descuento);
        System.out.printf("Total a pagar: %.2f%n", total);
        System.out.println("Puntos: " + puntos);
        System.out.println("====================");
    }
}