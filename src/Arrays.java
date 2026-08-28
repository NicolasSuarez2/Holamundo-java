public class Arrays {
    public static void main(String[] args) {
    // Declarar un arreglo de 5 enteros
    int[] notas = new int[5];

    // Asignar valores (el índice empieza en 0)
    notas[0] = 85;
    notas[1] = 90;
    notas[2] = 78;
    notas[3] = 92;
    notas[4] = 88;

    // Declarar y asignar en la misma línea
    int[] edades = {18, 20, 22, 19, 21};

    // Acceder a un elemento
    System.out.println(notas[0]); // 85

    // Recorrer con for
    for (int i = 0; i < notas.length; i++) {
    System.out.println("Nota " + (i+1) + ": " + notas[i]);
}
    // Recorrer con for-each (más simple, cuando no necesitas el índice)
    for (int nota : notas) {
    System.out.println(nota);
}
    }
}

