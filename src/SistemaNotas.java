import java.util.Scanner;

public class SistemaNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos estudiantes hay en el grupo? ");
        int n = sc.nextInt();
        sc.nextLine(); // limpiar el buffer

        String[] nombres = new String[n];
        double[] notas   = new double[n];
        int aprobados    = 0;
        double sumaTotal = 0;

        // Ingresar datos
        for (int i = 0; i < n; i++) {
            System.out.print("\nNombre del estudiante " + (i + 1) + ": ");
            nombres[i] = sc.nextLine();

            do {
                System.out.print("Nota (0.0 - 5.0): ");
                notas[i] = sc.nextDouble();
                sc.nextLine();
                if (notas[i] < 0 || notas[i] > 5) {
                    System.out.println("Nota inválida.");
                }
            } while (notas[i] < 0 || notas[i] > 5);

            sumaTotal += notas[i];
            if (notas[i] >= 3.0) aprobados++;
        }

        // Mostrar resultados
        System.out.println("\n========== RESULTADOS ==========");
        for (int i = 0; i < n; i++) {
            String estado = (notas[i] >= 3.0) ? "✓ Aprobado" : "✗ Reprobado";
            System.out.println(nombres[i] + ": " + notas[i] + " — " + estado);
        }

        System.out.println("\nPromedio del grupo: " + (sumaTotal / n));
        System.out.println("Aprobados: " + aprobados + " de " + n);
        System.out.println("Reprobados: " + (n - aprobados) + " de " + n);

        sc.close();
    }
}
