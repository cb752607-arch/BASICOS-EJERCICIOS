import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};

        System.out.println("Antes:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        System.out.print("\nIngrese el numero que desea eliminar: ");
        int eliminar = teclado.nextInt();

        int posicion = -1;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == eliminar) {
                posicion = i;
                break;
            }
        }

        System.out.println("Despues:");
        if (posicion == -1) {
            System.out.println("El numero no se encuentra en el arreglo.");
            for (int i = 0; i < numeros.length; i++) {
                System.out.print(numeros[i] + " ");
            }
        } else {
            for (int i = 0; i < numeros.length; i++) {
                if (i != posicion) {
                    System.out.print(numeros[i] + " ");
                }
            }
        }

        teclado.close();
    }
}
