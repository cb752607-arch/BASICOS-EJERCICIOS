public class Ejercicio11 {
    public static void main(String[] args) {
        int[] original = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        int[] copia = new int[original.length];

        for (int i = 0; i < original.length; i++) {
            copia[i] = original[i];
        }

        System.out.println("Arreglo original:");
        for (int i = 0; i < original.length; i++) {
            System.out.print(original[i] + " ");
        }

        System.out.println("\nArreglo copiado:");
        for (int i = 0; i < copia.length; i++) {
            System.out.print(copia[i] + " ");
        }
    }
}
