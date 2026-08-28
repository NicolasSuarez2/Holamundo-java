public class EjemploMetodos {

    // Método que no retorna nada (void) y no recibe parámetros
    public static void saludar() {
        System.out.println("¡Hola!");
    }

    // Método que recibe parámetros
    public static void saludarA(String nombre) {
        System.out.println("¡Hola, " + nombre + "!");
    }

    // Método que retorna un valor
    public static double calcularArea(double base, double altura) {
        return base * altura;
    }

    public static void main(String[] args) {
        saludar();                       // ¡Hola!
        saludarA("María");               // ¡Hola, María!
        double area = calcularArea(5, 3); // area = 15.0
        System.out.println("Área: " + area);
    }
}
