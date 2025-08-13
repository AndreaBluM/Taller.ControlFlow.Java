import java.util.Scanner;

public class Parqueadero {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Que tipo de vehiculo tienes? Ej Moto, Carro: ");
        String vehiculo = scanner.nextLine();
        System.out.println("Cual es su hora de llegada (0-23): ");
        int hora = scanner.nextInt();

        double totalCosto;
        switch (vehiculo.toLowerCase()){
            case "moto":
                totalCosto = 20;
                break;
            case "carro":
                totalCosto = 40;
                break;
            case "bicicleta":
                totalCosto = 10;
                break;
            default:
                System.out.println("Tipo de vehiculo no reconocido");
                return;
        }
        if (hora > 20 || hora < 6) {
            totalCosto = totalCosto * 1.20;
            System.out.println("Se aplico un recargo del 20%" + "\nEl total a pagar es: " + totalCosto);
        } else {
            System.out.println("El total a pagar es: " + totalCosto);
        }
    }
}
