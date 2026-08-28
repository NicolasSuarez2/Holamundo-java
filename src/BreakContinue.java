public class BreakContinue {
    public static void main(String[] args) {
        // break — sale completamente del ciclo
        for (int i = 1; i <= 10; i++) {
            if (i == 5) break; // para cuando i llega a 5
            System.out.println(i); // imprime 1, 2, 3, 4
        }

        // continue — salta a la siguiente iteración
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) continue; // salta los pares
            System.out.println(i); // imprime 1, 3, 5, 7, 9
        }
    }

}

