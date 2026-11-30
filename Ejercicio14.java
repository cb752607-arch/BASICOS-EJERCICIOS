public class Ejercicio14 {
    public static void main(String[] args) {
        int[] numeros = {20, 5, 30, 12, 3, 25, 10};

        for (int i = 0; i < numeros.length - 1; i++) {
            for (int j = 0; j < numeros.length - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int auxiliar = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = auxiliar;
                }
            }
        }

        for (int i = 0; i < numeros.length; i++) {
            System.out.println((i + 1) + "   " + numeros[i]);
        }
    }
}
