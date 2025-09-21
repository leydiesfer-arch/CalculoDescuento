/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculodescuento;

/**
 *
 * @author leydiesfer-arch
 */
public class CalculoDescuento {

    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        double descuento = (montoTotal / 100) * porcentajeDescuento;
        return descuento;
    }
    public static double calcularDescuento(double montoTotal) {
        return calcularDescuento(montoTotal, 10);
    }

    public static void main(String[] args) {
        double montoTotal = 200;

        double descuento = calcularDescuento(montoTotal);
        double montoFinal = montoTotal - descuento;

        System.out.println("Descuento(10%): $" + descuento);
        System.out.println("Monto final a pagar con descuento: $" + montoFinal);

        double porcentajeDescuento = 15;
        double descuento2 = calcularDescuento(montoTotal, porcentajeDescuento);
        double montoFinal2 = montoTotal - descuento2;

        System.out.println("\nDescuento(" + porcentajeDescuento + "%): $" + descuento2);
        System.out.println("Monto final a pagar con descuento: $" + montoFinal2);
    }
}
