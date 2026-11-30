public class Ejercicio07 {
    public static void main(String[] args) {
        int[] numeros = {2, 5, 8, 7, 10, 13, 14, 16, 19, 20};
        int impares = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 != 0) {
                impares++;
            }
        }

        System.out.println("Cantidad de numeros impares: " + impares);
    }
}
