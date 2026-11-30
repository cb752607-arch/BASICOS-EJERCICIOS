public class Ejercicio04 {
    public static void main(String[] args) {
        int[] numeros = {25, 60, 95, 12, 78};
        int mayor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }

        System.out.println("El numero mayor es: " + mayor);
    }
}
