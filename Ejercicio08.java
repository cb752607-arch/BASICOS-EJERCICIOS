25import java.util.Scanner;

public class Ejercicio08 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = {5, 10, 15, 20, 25, 30, 35, 40, 45, 50};
        boolean encontrado = false;

        System.out.print("Ingrese un numero: ");
        int buscar = teclado.nextInt();

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscar) {
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            System.out.println("Numero encontrado");
        } else {
            System.out.println("Numero no encontrado");
        }

        teclado.close();
    }
}
