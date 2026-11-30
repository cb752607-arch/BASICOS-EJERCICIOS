public class Ejercicio05 {
    public static void main(String[] args) {
        int[] numeros = {25, 14, 4, 60, 18};
        int menor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        System.out.println("El numero menor es: " + menor);
    }
}
