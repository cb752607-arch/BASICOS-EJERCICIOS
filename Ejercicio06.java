public class Ejercicio06 {
    public static void main(String[] args) {
        int[] numeros = {2, 5, 8, 7, 10, 13, 14, 16, 19, 20};
        int pares = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                pares++;
            }
        }

        System.out.println("Cantidad de numeros pares: " + pares);
    }
}
