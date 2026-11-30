import java.util.Scanner;

public class Ejercicio13 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = {8, 4, 8, 2, 8, 5, 8, 9, 3, 1};
        int contador = 0;

        System.out.print("Ingrese el numero que desea buscar: ");
        int buscar = teclado.nextInt();

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscar) {
                contador++;
            }
        }

        System.out.println("El numero " + buscar + " aparece " + contador + " veces.");
        teclado.close();
    }
}
