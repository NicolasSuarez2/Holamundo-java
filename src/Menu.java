import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENÚ ===");
            System.out.println("1. Saludar");
            System.out.println("2. Despedirse");
            System.out.println("3. Fracasar");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("¡Hola!");
                    break;
                case 2:
                    System.out.println("¡Hasta luego!");
                    break;
                case 3:
                    System.out.println("¡Fracasaste!");
                    break;
            }
        } while (opcion != 0);

        System.out.println("Programa terminado.");
        sc.close();
    }
}
