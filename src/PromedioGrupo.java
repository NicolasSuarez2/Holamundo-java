import java.util.Scanner;

public class PromedioGrupo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos estudiantes hay? ");
        int n = sc.nextInt();

        double[] notas = new double[n];
        double suma = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Nota del estudiante " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
            suma += notas[i];
        }

        double promedio = suma / n;
        System.out.println("Promedio del grupo: " + promedio);

        sc.close();
    }
}
