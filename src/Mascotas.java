import java.util.Scanner;

public class Mascotas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Que tipo de mascota tienes? Ej. Gato, Perro: ");
        String tipo = scanner.nextLine();
        System.out.println("Que edad tiene tu mascota?: ");
        int edad = scanner.nextInt();

        if ( (tipo.toUpperCase().equals("GATO") || tipo.toUpperCase().equals("PERRO")) && edad > 5 ) {
            System.out.println("Se recomienda una vacunacion adicional para su mascota");
        }

        switch (tipo.toLowerCase()){
            case "perro":
                System.out.println("Su Veterinario asignado es Carlos Menezes ir a la sala 3");
                break;
            case "gato":
                System.out.println("Su veterinario asignado es Camila Cuartas ir a la sala 8");
                break;

        }
    }
}
