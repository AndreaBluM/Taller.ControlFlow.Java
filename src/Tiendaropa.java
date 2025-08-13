import java.util.Scanner;

public class Tiendaropa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Especifique que prenda quiere comprar Ej camisa, pantalon, chaqueta: ");
        String tipo = scanner.nextLine();
        System.out.println("Cuantas prendas llevaras en total: ");
        int cantidad = scanner.nextInt();

        double precioPrenda;
        switch (tipo.toLowerCase()) {
            case "camisa":
                precioPrenda = 20.0;
                break;
            case "pantalon":
                precioPrenda = 30.0;
                break;
            case "chaqueta":
                precioPrenda = 50.0;
                break;
            default:
                System.out.println("Tipo de prenda no reconocido");
                return;
        }
        if(cantidad > 5){
            double descuento = precioPrenda * 0.15;
            double totalCompra = (precioPrenda - descuento) * cantidad;
            System.out.println("Se aplico un descuento del 15% por comprar mas de 5 prendas");
            System.out.println("El total a pagar se cu compra es: " + totalCompra);
        } else {
            double totalCompra = precioPrenda * cantidad;
            System.out.println("El total a pagar es: " + totalCompra);
        }
    }
}
