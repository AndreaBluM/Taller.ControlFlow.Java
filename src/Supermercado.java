import java.util.Scanner;

public class Supermercado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el total de la compra:");
        int totalCompra = scanner.nextInt();
        System.out.println("Ingresa el numero de productos:");
        int numeroProductos = scanner.nextInt();
        System.out.println("Tienes Membresia? (true/false)");
        boolean tieneMembresia = scanner.nextBoolean();

        if(tieneMembresia && numeroProductos > 5){
            System.out.println("descuento del 10 y del 5% aplicado");
            double descuento = totalCompra * 0.10 + totalCompra * 0.05;
            double totalConDescuento = totalCompra - descuento;
            System.out.println("Total con descuento: " + totalConDescuento);
        } else if (tieneMembresia) {
            System.out.println("Descuento del 10%");
            double descuento = totalCompra * 0.10;
            double totalConDescuento = totalCompra - descuento;
            System.out.println("El total de la compra es: " + totalConDescuento);
        } else if (numeroProductos > 5) {
            System.out.println("Descuento del 5%");
            double descuento = totalCompra * 0.05;
            double totalConDescuento = totalCompra - descuento;
            System.out.println("El total de la compra es: " + totalConDescuento);
        } else {
            System.out.println("No se le agrego ningun descuento");
            System.out.println("El total de la compra es: " + totalCompra);
        }
    }
}
