import java.util.Scanner;
import biblioteca.FuncionesTaquilla;

public class CineDeBryan {

    public static void main(String[] args) {
        Scanner ingreso = new Scanner(System.in);

        FuncionesTaquilla.mostrarTitulo();

        System.out.print("Ingrese el nombre del cliente: ");
        String comprador = ingreso.nextLine();

        System.out.print("Ingrese la cantidad de entradas: ");
        int boletos = ingreso.nextInt();

        System.out.print("Ingrese el precio de cada entrada: ");
        double valorBoleto = ingreso.nextDouble();

        double montoBruto = FuncionesTaquilla.calcularSubtotal(boletos, valorBoleto);
        double ahorro = FuncionesTaquilla.calcularDescuento(montoBruto, boletos);
        double importePagar = montoBruto - ahorro;
        int creditos = FuncionesTaquilla.calcularPuntos(importePagar);

        FuncionesTaquilla.mostrarTicket(comprador, montoBruto, ahorro, importePagar, creditos);
    }
}