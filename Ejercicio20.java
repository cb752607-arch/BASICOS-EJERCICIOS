public class Ejercicio20 {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10,
                         11, 12, 13, 14, 15, 16, 17, 18, 19, 20};
        int[] pares = new int[numeros.length];
        int[] impares = new int[numeros.length];
        int cantidadPares = 0;
        int cantidadImpares = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                pares[cantidadPares] = numeros[i];
                cantidadPares++;
            } else {
                impares[cantidadImpares] = numeros[i];
                cantidadImpares++;
            }
        }

        System.out.println("Numeros pares:");
        for (int i = 0; i < cantidadPares; i++) {
            System.out.print(pares[i] + " ");
        }

        System.out.println("\nNumeros impares:");
        for (int i = 0; i < cantidadImpares; i++) {
            System.out.print(impares[i] + " ");
        }
    }
}
